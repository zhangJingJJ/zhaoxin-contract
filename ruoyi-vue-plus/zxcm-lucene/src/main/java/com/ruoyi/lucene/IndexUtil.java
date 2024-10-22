package com.ruoyi.lucene;

import java.io.IOException;
import java.nio.file.FileSystems;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.lucene.model.DocumentModel;
import com.ruoyi.lucene.model.SearchResult;

import org.apache.lucene.analysis.Analyzer;
import org.apache.lucene.document.Document;
import org.apache.lucene.document.Field;
import org.apache.lucene.document.StringField;
import org.apache.lucene.document.TextField;
import org.apache.lucene.index.DirectoryReader;
import org.apache.lucene.index.IndexReader;
import org.apache.lucene.index.IndexWriter;
import org.apache.lucene.index.IndexWriterConfig;
import org.apache.lucene.index.Term;
import org.apache.lucene.queryparser.classic.ParseException;
import org.apache.lucene.queryparser.classic.QueryParser;
import org.apache.lucene.search.BooleanClause.Occur;
import org.apache.lucene.search.BooleanQuery;
import org.apache.lucene.search.BooleanQuery.Builder;
import org.apache.lucene.search.IndexSearcher;
import org.apache.lucene.search.Query;
import org.apache.lucene.search.ScoreDoc;
import org.apache.lucene.search.TermQuery;
import org.apache.lucene.search.TopDocs;
import org.apache.lucene.search.highlight.Fragmenter;
import org.apache.lucene.search.highlight.Highlighter;
import org.apache.lucene.search.highlight.InvalidTokenOffsetsException;
import org.apache.lucene.search.highlight.QueryScorer;
import org.apache.lucene.search.highlight.SimpleFragmenter;
import org.apache.lucene.search.highlight.SimpleHTMLFormatter;
import org.apache.lucene.store.Directory;
import org.apache.lucene.store.FSDirectory;
import org.wltea.analyzer.lucene.IKAnalyzer;

public class IndexUtil {
 
	public static final int showMax=100;
	
	// 创建索引
	public synchronized static void createIndex(List<DocumentModel> list, String indexFolder) throws IOException {
		// 创建文档的集合
		Collection<Document> docs = new ArrayList<>();
		for (int i = 0; i < list.size(); i++) {
			DocumentModel m = list.get(i);
			// 创建文档对象
			Document document1 = new Document();
			// StringField会创建索引，但是不会被分词，TextField，即创建索引又会被分词。
			document1.add(new StringField("fileId", m.getFileId(), Field.Store.YES));
			document1.add(new StringField("chargeId", m.getChargeId(), Field.Store.YES));
			document1.add(new StringField("fileName", m.getFileName(), Field.Store.YES));
			document1.add(new StringField("contractCode", m.getContractCode(), Field.Store.YES));
			document1.add(new StringField("contractId", m.getContractId(), Field.Store.YES));
			document1.add(new StringField("contractName", m.getContractName(), Field.Store.YES));
			document1.add(new StringField("chargeName", m.getChargeName(), Field.Store.YES));
			document1.add(new TextField("content", m.getContent(), Field.Store.YES));
			document1.add(new StringField("tenantId", m.getTenantId(), Field.Store.YES));

			docs.add(document1);
		}

		// 索引目录类,指定索引在硬盘中的位置，我的设置为D盘的indexDir文件夹
		Directory directory = FSDirectory.open(FileSystems.getDefault().getPath(indexFolder));
		// 引入IK分词器
		Analyzer analyzer = new MyIKAnalyzer();
		// 索引写出工具的配置对象，这个地方就是最上面报错的问题解决方案
		IndexWriterConfig conf = new IndexWriterConfig(analyzer);
		// 设置打开方式：OpenMode.APPEND 会在索引库的基础上追加新索引。OpenMode.CREATE会先清空原来数据，再提交新的索引
		conf.setOpenMode(IndexWriterConfig.OpenMode.CREATE_OR_APPEND);
		// 创建索引的写出工具类。参数：索引的目录和配置信息
		IndexWriter indexWriter = new IndexWriter(directory, conf);
		// 把文档集合交给IndexWriter
		indexWriter.addDocuments(docs);
		// 提交
		indexWriter.commit();
		// 关闭
		indexWriter.close();
	}

	public static SearchResult searchIndex(String searchKey, List<String> chargeIds, String indexFolder)
			throws IOException, ParseException, InvalidTokenOffsetsException {
		Directory directory = FSDirectory.open(FileSystems.getDefault().getPath(indexFolder));
		// 索引读取工具
		IndexReader reader = DirectoryReader.open(directory);
		// 索引搜索工具
		IndexSearcher searcher = new IndexSearcher(reader);

		// 权限处理
		Builder chargeIdBuilder = new BooleanQuery.Builder();
		for (String s : chargeIds) {
			TermQuery termQuery = new TermQuery(new Term("chargeId", s));
			chargeIdBuilder.add(termQuery, Occur.SHOULD);
		}
		Query permissionQuery = chargeIdBuilder.build();

		// 查询 content 包含 缓存
		QueryParser contentQueryParser = new QueryParser("content", new MyIKAnalyzer());
		Query contentQuery = contentQueryParser.parse(searchKey);
		
		//租户查询器
		TermQuery tenantQuery = new TermQuery(new Term("tenantId", LoginHelper.getTenantId()));
		
		// 布尔运算：
		// MUST + MUST = 求2个都有的部分
		Query query = null;
		if(chargeIds.size()>0) {
			query = new BooleanQuery.Builder().add(tenantQuery, Occur.MUST).add(permissionQuery, Occur.MUST).add(contentQuery, Occur.MUST).build();
		} else {
			query = new BooleanQuery.Builder().add(tenantQuery, Occur.MUST).add(contentQuery, Occur.MUST).build();
			//query = new BooleanQuery.Builder().add(contentQuery, Occur.MUST).build();
		}

		// 获取前100条记录
		TopDocs topDocs = searcher.search(query, showMax);
		// 获取总条数
		System.out.println("本次搜索共找到" + topDocs.totalHits + "条数据");

		SimpleHTMLFormatter simpleHTMLFormatter = new SimpleHTMLFormatter("<span style='color:red'>", "</span>");
		Highlighter highlighter = new Highlighter(simpleHTMLFormatter, new QueryScorer(query));
		Fragmenter fragmenter = new SimpleFragmenter(200); // 高亮后的段落范围在100字内
		highlighter.setTextFragmenter(fragmenter);

		// 获取得分文档对象（ScoreDoc）数组.SocreDoc中包含：文档的编号、文档的得分
		ScoreDoc[] scoreDocs = topDocs.scoreDocs;
		List<DocumentModel> documents = new ArrayList<DocumentModel>();
		for (ScoreDoc scoreDoc : scoreDocs) {
			// 取出文档编号
			int docID = scoreDoc.doc;
			// 根据编号去找文档
			Document doc = reader.document(docID);
			String contentShow = highlighter.getBestFragment(new MyIKAnalyzer(), "content", doc.get("content"));

			DocumentModel model = new DocumentModel();
			model.setContentShow(contentShow);
			model.setContractCode(doc.get("contractCode"));
			model.setContractId(doc.get("contractId"));
			model.setFileId(doc.get("fileId"));
			model.setFileName(doc.get("fileName"));
			model.setContractName(doc.get("contractName"));
			model.setChargeId(doc.get("chargeId"));
			model.setChargeName(doc.get("chargeName"));
			documents.add(model);
		}
		
		SearchResult result = new SearchResult();
		result.setTotal(topDocs.totalHits.value);
		result.setDocuments(documents);
		result.setShowMax(showMax);
		return result;
	}

	public static void deleteAll(String indexFolder) {
		IndexWriter writer = null;
		try {
			// 索引目录类,指定索引在硬盘中的位置，我的设置为D盘的indexDir文件夹
			Directory directory = FSDirectory.open(FileSystems.getDefault().getPath(indexFolder));
			// 引入IK分词器
			Analyzer analyzer = new MyIKAnalyzer();
			// 索引写出工具的配置对象，这个地方就是最上面报错的问题解决方案
			IndexWriterConfig conf = new IndexWriterConfig(analyzer);
			// 设置打开方式：OpenMode.APPEND 会在索引库的基础上追加新索引。OpenMode.CREATE会先清空原来数据，再提交新的索引
			conf.setOpenMode(IndexWriterConfig.OpenMode.CREATE_OR_APPEND);
			// 创建索引的写出工具类。参数：索引的目录和配置信息
			writer = new IndexWriter(directory, conf);

			// 删除所有的数据
			writer.deleteAll();

			// 提交事物
			writer.commit();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				writer.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	
	public static void deleteByContractId(String indexFolder, String contractId) {
		IndexWriter writer = null;
		try {
			// 索引目录类,指定索引在硬盘中的位置，我的设置为D盘的indexDir文件夹
			Directory directory = FSDirectory.open(FileSystems.getDefault().getPath(indexFolder));
			// 引入IK分词器
			Analyzer analyzer = new MyIKAnalyzer();
			// 索引写出工具的配置对象，这个地方就是最上面报错的问题解决方案
			IndexWriterConfig conf = new IndexWriterConfig(analyzer);
			// 设置打开方式：OpenMode.APPEND 会在索引库的基础上追加新索引。OpenMode.CREATE会先清空原来数据，再提交新的索引
			conf.setOpenMode(IndexWriterConfig.OpenMode.CREATE_OR_APPEND);
			// 创建索引的写出工具类。参数：索引的目录和配置信息
			writer = new IndexWriter(directory, conf);

			// 删除指定合同的数据
			writer.deleteDocuments(new Term("contractId", contractId));

			// 提交事物
			writer.commit();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				writer.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	
	public static void main(String args[]) throws IOException, ParseException, InvalidTokenOffsetsException {
//		List<DocumentModel> testModel = new ArrayList<DocumentModel>();
//		DocumentModel model = new DocumentModel();
//		model.setChargeId("1");
//		model.setFileId("1");
//		model.setContractCode("123");
//		model.setContractId("123");
//		model.setContractName("123");
//		model.setFileName("123");
//		model.setChargeName("123");
//		model.setContent(" '像尚学堂之类培训机构，说是4个月培训后就业，还是就业后用工资还学费，每月922，一共12900.“JAVA+Android+云计算+海量数据处理”高薪就业课程 这是他们的培训课程，一共7个阶段，我觉得4个月学会编程根本不现实啊，有大神看看可靠吗？');\r\n" + 
//				"INSERT INTO `t_type` VALUES ('85', 'java基础知识', '1005', '1、面向对象的特征有哪些方面？\\r\\n答：面向对象的特征主要有以下几个方面：\\r\\n- 抽象：抽象是将一类对象的共同特征总结出来构造类的过程，包括数据抽象和行为抽象两方面。抽象只关注对象有哪些属性和行为，并不关注这些行为的细节是什么。\\r\\n- 继承：继承是从已有类得到继承信息创建新类的过程。提供继承信息的类被称为父类（超类、基类）；得到继承信息的类被称为子类（派生类）。继承让变化中的软件系统有了一定的延续性，同时继承也是封装程序中可变因素的重要手段（如果不能理解请阅读阎宏博士的《Java与模式》或《设计模式精解》中关于桥梁模式的部分）。\\r\\n- 封装：通常认为封装是把数据和操作数据的方法绑定起来，对数据的访问只能通过已定义的接口。面向对象的本质就是将现实世界描绘成一系列完全自治、封闭的对象。我们在类中编写的方法就是对实现细节的一种封装；我们编写一个类就是对数据和数据操作的封装。可以说，封装就是隐藏一切可隐藏的东西，只向外界提供最简单的编程接口（可以想想普通洗衣机和全自动洗衣机的差别，明显全自动洗衣机封装更好因此操作起来更简单；我们现在使用的智能手机也是封装得足够好的，因为几个按键就搞定了所有的事情）。\\r\\n- 多态性：多态性是指允许不同子类型的对象对同一消息作出不同的响应。简单的说就是用同样的对象引用调用同样的方法但是做了不同的事情。多态性分为编译时的多态性和运行时的多态性。如果将对象的方法视为对象向外界提供的服务，那么运行时的多态性可以解释为：当A系统访问B系统提供的服务时，B系统有多种提供服务的方式，但一切对A系统来说都是透明的（就像电动剃须刀是A系统，它的供电系统是B系统，B系统可以使用电池供电或者用交流电，甚至还有可能是太阳能，A系统只会通过B类对象调用供电的方法，但并不知道供电系统的底层实现是什么，究竟通过何种方式获得了动力）。方法重载（overload）实现的是编译时的多态性（也称为前绑定），而方法重写（override）实现的是运行时的多态性（也称为后绑定）。运行时的多态是面向对象最精髓的东西，要实现多态需要做两件事：1). 方法重写（子类继承父类并重写父类中已有的或抽象的方法）；2). 对象造型（用父类型引用引用子类型对象，这样同样的引用调用同样的方法就会根据子类对象的不同而表现出不同的行为");
//		testModel.add(model);
//		IndexUtil.createIndex(testModel, "D:\\testIndex");
//		IndexUtil.deleteByContractId("D:\\testIndex", "123");
//		List<DocumentModel> result = IndexUtil.searchIndex("尚学堂", new ArrayList<String>(), "D:\\testIndex");
//		System.out.println(result.get(0).getContentShow());
	}

}
