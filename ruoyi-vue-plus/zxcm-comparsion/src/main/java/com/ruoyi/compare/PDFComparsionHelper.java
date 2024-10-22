package com.ruoyi.compare;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.LinkedList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationTextMarkup;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.pdfbox.text.TextPosition;

import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.compare.DiffUtil.Operation;
import com.ruoyi.compare.result.CompareResult;
import com.ruoyi.compare.result.Position;

/**
 * 处理文本变更的新增部分
 * @author huibi
 *
 */
public class PDFComparsionHelper extends PDFTextStripper {

	public List<TextPosition> position = new ArrayList<TextPosition>(); //所有文本的位置
	public List<Integer> pageInfo = new ArrayList<Integer>();
    
	public PDFComparsionHelper() throws IOException {
		super();
		// TODO Auto-generated constructor stub
	}
	
	//添加Annotation
    public static void addAnnotation(PDDocument doc,int pageNum,float minX,float minY,float maxX, float maxY,String prefix, String tips) {
    	if(StringUtils.isEmpty(tips.trim())) {
    		return;
    	}
    	
    	PDPage page = (PDPage) doc.getDocumentCatalog().getPages().get(pageNum);
		List<PDAnnotation> annots = null;
		float width = page.getMediaBox().getWidth();
		float height = page.getMediaBox().getHeight();
		
		try {
			annots = page.getAnnotations();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
         PDAnnotationTextMarkup markup = new PDAnnotationTextMarkup(PDAnnotationTextMarkup.SUB_TYPE_STRIKEOUT);
         PDColor yellow = new PDColor(new float[] { 1, 1, 0 }, PDDeviceRGB.INSTANCE);
         markup.setColor(yellow);
         PDRectangle position = new PDRectangle();
         position.setLowerLeftX(minX);  //离页面左下角的x坐标
         position.setLowerLeftY(height-minY);   //离页面左下角的y坐标
         position.setUpperRightX(maxX);  //
         position.setUpperRightY(height-maxY);
         markup.setRectangle(position);

         float[] quads = new float[8];

         quads[0] = position.getLowerLeftX(); // x1
         quads[1] = position.getUpperRightY() - 2; // y1
         quads[2] = position.getUpperRightX(); // x2
         quads[3] = quads[1]; // y2
         quads[4] = quads[0]; // x3
         quads[5] = position.getLowerLeftY() - 2; // y3
         quads[6] = quads[2]; // x4
         quads[7] = quads[5]; // y5

         markup.setQuadPoints(quads);
         markup.setSubtype("Highlight");
         markup.setModifiedDate(Calendar.getInstance().getTime().toString());
         markup.setContents(prefix+tips);
         annots.add(markup);
    }
    
    public static void main(String args[]) throws Exception {
    	//D:\java project\document\Resources/temp\2022/11/16/bbcc5bc252b54cf789c8d60824cdd239.pdf
    	//D:\java project\document\Resources/temp\2022/11/16/719d6efc557d4425a96412272e2a4f8c.pdf
    	String file1 = "D:\\java project\\document\\Resources/temp\\2022/11/16/bbcc5bc252b54cf789c8d60824cdd239.pdf";
		String file2 = "D:\\java project\\document\\Resources/temp\\2022/11/16/719d6efc557d4425a96412272e2a4f8c.pdf";
		String file3 = "D:\\contractPRO\\contract1\\ruoyi-vue-plus\\zxcm-comparsion\\file\\result.pdf";
		String file4 = "D:\\contractPRO\\contract1\\ruoyi-vue-plus\\zxcm-comparsion\\file\\result1.pdf";
     	
    	PDFComparsionHelper.compare(file1, file2, file3, file4);
    }
    
  
    public static List<CompareResult> compare(String oldFile, String newFile, String destOld, String destNew) throws Exception {
        PDDocument oldDocument = null;
        PDDocument newDocument = null;
        String oldContent = "";
        String newContent = "";
        //创建比对结果集
        List<CompareResult> results = new ArrayList<CompareResult>();
        //原始文档数据
        List<TextPosition> oldPosition = new ArrayList<TextPosition>(); 
    	List<Integer> oldPageInfo = new ArrayList<Integer>();
        int oldCurrentPosition = 0;
        //新文档数据
        List<TextPosition> newPosition = new ArrayList<TextPosition>(); 
    	List<Integer> newPageInfo = new ArrayList<Integer>();
        int newCurrentPosition = 0;
        
        try {
            oldDocument = PDDocument.load( new File(oldFile) );
            PDFComparsionHelper stripper = new PDFComparsionHelper();
            stripper.setSortByPosition( true );
            stripper.setStartPage( 0 );
            stripper.setEndPage( oldDocument.getNumberOfPages() );
            oldContent = stripper.getText(oldDocument);
            oldPosition = stripper.getPosition();
            oldPageInfo = stripper.getPageInfo();
            
            newDocument = PDDocument.load( new File(newFile) );
            PDFComparsionHelper stripper2 = new PDFComparsionHelper();
            stripper2.setSortByPosition( true );
            stripper2.setStartPage( 0 );
            stripper2.setEndPage( newDocument.getNumberOfPages() );
            newContent = stripper2.getText(newDocument);
            newPosition = stripper2.getPosition();
            newPageInfo = stripper2.getPageInfo();
            
           
    		//System.out.println(content);
	        DiffUtil dmp = new DiffUtil();
	        LinkedList<DiffUtil.Diff> diff = dmp.diff_main(oldContent, newContent);
	        dmp.diff_cleanupSemantic(diff);
	        
			//如果文本差异数量过大，比对没有意义
			if(diff.size()>10000) {
				throw new ServiceException("文档差异过大，比对失败");
			}
	        
	        for(DiffUtil.Diff d : diff) {
	        	String realText = d.text.replaceAll("¶", "").replaceAll("\r", "").replaceAll("\n","");

                //记录比对结果
	        	if(oldCurrentPosition >= oldPosition.size()) {
	        	    oldCurrentPosition = oldPosition.size() - 1;
	        	}
	        	if(newCurrentPosition >= newPosition.size()) {
	        	    newCurrentPosition = newPosition.size() - 1;
	        	}
                TextPosition p1 = oldPosition.get(oldCurrentPosition);
                TextPosition p2 = newPosition.get(newCurrentPosition);
                int page1 = oldPageInfo.get(oldCurrentPosition);
                int page2 = newPageInfo.get(newCurrentPosition);
                //有时候查到的是个null字符，并且获取不到位置，这个时候获取下一个字符。
                if(p1 == null && oldPosition.size()>oldCurrentPosition+1) {
                    p1 = oldPosition.get(oldCurrentPosition+1);
                    page1 = oldPageInfo.get(oldCurrentPosition +1);
                }
                if(p2 == null && newPosition.size()>newCurrentPosition+1) {
                    p2 = newPosition.get(newCurrentPosition+1);
                    page2 = newPageInfo.get(newCurrentPosition+1);
                }
                if(!StringUtils.isEmpty(realText.trim())) {
                    //当比对结果就是符号问题时，跳过。
                    CompareResult result = new CompareResult(new Position(p1, page1), new Position(p2, page2), d);
                    results.add(result);
                }
               
	        	
	        	//文档匹配算法中没有处理\n，所以多行的内容可能认为是一行
	        	if(d.operation == Operation.EQUAL) {
	        		//坐标跳转
	        		oldCurrentPosition += realText.length();
	        		newCurrentPosition += realText.length();
	        	}
	        	
	        	if(d.operation == Operation.INSERT) {
	        	    //添加
	        		findTextAndAnn(newDocument, newPosition, newPageInfo, newCurrentPosition, realText, "新增：\r\n");
	        		//坐标跳转
	        		newCurrentPosition += realText.length();
	        	}
	        	
        		if(d.operation == Operation.DELETE) {
        			//System.out.println(d);
        			findTextAndAnn(oldDocument, oldPosition, oldPageInfo, oldCurrentPosition, realText, "删除：\r\n");
        			//坐标跳转
            		oldCurrentPosition += realText.length();
        		}
        	}
	        
	        oldDocument.save(destOld);
	        newDocument.save(destNew);
        } catch(ServiceException e) {
        	 if( oldDocument != null ) {
                 oldDocument.close();
             }
             if( newDocument != null ) {
                 newDocument.close();
             }
             throw e;
        }
        catch(Exception e) {
        	e.printStackTrace();
        }
        finally {
            if( oldDocument != null ) {
                oldDocument.close();
            }
            if( newDocument != null ) {
                newDocument.close();
            }
            
        }
        return results;
    }
    
    //找到文本内容，并且添加注释
	private static void findTextAndAnn(PDDocument oldDocument, List<TextPosition> oldPosition,
			List<Integer> oldPageInfo, int oldCurrentPosition, String realText, String typeName) {
		if(oldCurrentPosition >=  oldPageInfo.size()) {
			return; //特殊情况处理，发生原因未知，不能删除
		}
		
		StringBuilder s = new StringBuilder(); 
		String tips = "";
		TextPosition p = null;
		for(int i = 0; i < realText.length(); i++) {
			 p = oldPosition.get(oldCurrentPosition+i);
			
			if(p!=null) {
				s.append(oldPosition.get(oldCurrentPosition+i).getUnicode());
			}
		}
		if(s.toString().length()> 160) {
			tips = s.subSequence(0, 150) + "...";
		}else {
			tips = s.toString();
		}
		
		float minX=0,minY=0,maxX=0,maxY=0,height=0,width=0;
		int prePage = oldPageInfo.get(oldCurrentPosition);//获取初始字符的页码
		
		//如果文本内容过大会很占用内存，而且这俩个文档差距过大比对没有意义
		if(realText.length()>10000) {
			throw new ServiceException("文档差异过大，比对失败");
		}
		for(int i = 0; i < realText.length(); i++) {
			//System.out.println(i);
			p = oldPosition.get(oldCurrentPosition+i);
			int currentPage = oldPageInfo.get(oldCurrentPosition+i);
			if(currentPage != prePage) {
				//当出现分页的时候，分开标注，每页都做标记
				addAnnotation(oldDocument, prePage , minX, minY,maxX,maxY,typeName,tips);
				//重置坐标信息,重置页码信息
				minX=0;minY=0;maxX=0;maxY=0;height=0;width=0;
				prePage = currentPage;
			}
			if(p!=null) {
				if(maxY == 0) {
					maxY = p.getYDirAdj();
				}
				
				//判断y坐标是否相同，如果不同认为是一个新行
				if(p.getY() != maxY) {
					addAnnotation(oldDocument, prePage , minX, minY,maxX,maxY,typeName,s.toString());
					//重置坐标信息
					minX=0;minY=0;maxX=0;height=0;width=0;maxY = p.getYDirAdj();
				}
				
				if(p.getHeight()*2 > height) {
					//判断字体大小，默认取最大的字体
					//System.out.println(p.getX()+"---"+p.getWidth() + "--" +height +"--"+p.getWidth()+"--"+p.getHeight());
					height = p.getHeight()*2;
					
				}
				
				if(minX==0 || p.getXDirAdj()<minX) {
					minX = p.getXDirAdj();
				}
				if(maxX==0 || (p.getXDirAdj()+p.getWidth())>maxX) {
					maxX = p.getXDirAdj()+p.getWidth();
				}
				if(minY==0 || (p.getYDirAdj()-height)<minY) {
					minY = p.getYDirAdj()-height;
				}
			}
		}
		addAnnotation(oldDocument, prePage , minX, minY,maxX,maxY,typeName,tips);
	}
    
    @Override
    protected void writeWordSeparator() throws IOException
    {
    	position.add(null);
    	pageInfo.add(this.getCurrentPageNo()-1);
    	output.write(getWordSeparator());
    }
    
  
    /**
     * Override the default functionality of PDFTextStripper.writeString()
     */
    @Override
    protected void writeString(String string, List<TextPosition> textPositions) throws IOException {
        if(textPositions.size()>0) {
            TextPosition text = textPositions.get(0);
            //判断文字的位置，如果文字位置过高或者过低，我们认为是页眉页脚内容。
            //页眉和页脚不计算到内容比对中。
            //A4纸大小210mm x 297mm，一般页眉和页脚的高度都是25.4mm
            //实际使用中发现经常会低于25.4，基于日常经验设置20左右。
            float height = text.getPageHeight();
            float y = text.getYDirAdj();
            if(y/height < 20f/297f) {
                return;
            }
            if(y/height > (297f-20f)/297f) {
                return;
            }
        }
        
        for (TextPosition text : textPositions) {
        	position.add(text);
        	pageInfo.add(this.getCurrentPageNo()-1);
        }
        super.writeString(string);
    }

	public List<TextPosition> getPosition() {
		return position;
	}

	public void setPosition(List<TextPosition> position) {
		this.position = position;
	}

	public List<Integer> getPageInfo() {
		return pageInfo;
	}

	public void setPageInfo(List<Integer> pageInfo) {
		this.pageInfo = pageInfo;
	}
}
