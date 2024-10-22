import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Stream;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.alibaba.druid.util.StringUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;

public class ExcelCompare {

	/*
	 * 
	 * 从excel中读取所有的合同编号
	 */
	public List<String> getExcel(String filePath) {
		List<String> result = new ArrayList<String>();
        InputStream fis = null;
        System.out.println("输出excel匹配结果");
        try {
            fis = new FileInputStream(filePath);
            Workbook workbook = null;
            if (filePath.endsWith(".xlsx")) {
                workbook = new XSSFWorkbook(fis);
            } else if (filePath.endsWith(".xls") || filePath.endsWith(".et")) {
                workbook = new HSSFWorkbook(fis);
            }
            fis.close();
            /* 读EXCEL文字内容 */
            // 获取第一个sheet表，也可使用sheet表名获取
            Sheet sheet = workbook.getSheetAt(0);
            // 获取行
            Iterator<Row> rows = sheet.rowIterator();
            Row row;
            Cell cell;
 
            while (rows.hasNext()) {
                row = rows.next();
                // 获取单元格
                Cell thisCell = row.getCell(3);
                String contractCode = "";
                if (thisCell.getCellType() == CellType.NUMERIC) {
                	contractCode= ""+row.getCell(3).getNumericCellValue();
                }else {
                	contractCode= row.getCell(3).getStringCellValue();
                }
                
                result.add(contractCode);
                //System.out.println(row.getRowNum()+"-"+contractCode);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (null != fis) {
                try {
                    fis.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        return result;
    }
	
	/**
	 * 查询第一个列表中有，第二个列表中没有的数据
	 * @param excelData
	 * @param textData
	 */
	public void findBinA(List<String> data1, List<String> data2, List<String> result) {
		for(int i = 0 ;i<data1.size(); i++) {
			boolean hasEqual = false;
			String equalFile = "";
			for(int j = 0; j<data2.size();j++) {
				String key1 = data1.get(i);
				String key2 = data2.get(j);
				if(key2.contains(key1)) {
					hasEqual = true;
					if(!StringUtils.isEmpty(equalFile)) {
						if(equalFile.contains("$")) {
							equalFile +=";";
						} else {
							equalFile +="$";
						}
						
					}
					if(key2.equals(";")) {
						key2.replace(";", "#");
					}
					equalFile += key2;
					
				}
			}
			
			if(!hasEqual) {
				//result.add("匹配失败： 第"+i+"条："+data1.get(i));
				result.add("匹配失败");
			} else {
				//result.add("匹配成功： 第"+i+"条："+data1.get(i)+"  文件："+equalFile);
				System.out.println(equalFile.substring(1,equalFile.length()));
//				System.out.println(data1.get(i).substring(0,data1.get(i).length()));
				result.add("/profile/upload/contractStock"+equalFile.substring(1,equalFile.length()));
			}
		}
	}
	
	/**
	 * 查询第二个列表中有，第一个列表中没有匹配
	 * @param excelData
	 * @param textData
	 */
	public void findAinB(List<String> data1, List<String> data2, List<String> result) {
		for(int i = 0 ;i<data2.size(); i++) {
			boolean hasEqual = false;
			for(int j = 0; j<data1.size();j++) {
				String key1 = data1.get(j);
				String key2 = data2.get(i);
				if(key2.contains(key1)) {
					hasEqual = true;
					break;
				}
			}
			
			if(!hasEqual) {
				result.add("匹配失败的文件："+data2.get(i));
			}
		}
	}

	/**
	 * txt中读取信息
	 * @param fileName
	 * @return
	 * @throws IOException
	 */
	public List<String> getText(String fileName) throws IOException {
		//使用linux命令导入文件的txt列表
		//# find /data -name '*.pdf' >pdf.txt
		
		// 读取文件内容到Stream流中，按行读取
		Stream<String> lines = Files.lines(Paths.get(fileName));

		// 随机行顺序进行数据处理
		List<String> list = new ArrayList<String>();
		lines.forEach(ele -> {
			//if(ele.contains("contractStock")) {
				list.add(ele);
				//System.out.println(ele);
			//}
			
			
		});
		return list;
	}

	/**
	 * 查询是否有中文
	 * @param name
	 * @return
	 */
	public boolean checkname(String name) {
		int n = 0;
		for (int i = 0; i < name.length(); i++) {
			n = (int) name.charAt(i);
			if (!(19968 <= n && n < 40869)) {
				return false;
			}
		}
		return true;
	}
	
	public void writeToCsv(String fileName, List<String> result) throws IOException {
		File writeFile = new File(fileName);
		if(!writeFile.exists()) {
			writeFile.createNewFile();
		}
		 
        try{
            //第二步：通过BufferedReader类创建一个使用默认大小输出缓冲区的缓冲字符输出流
            OutputStreamWriter out = new OutputStreamWriter( new FileOutputStream(writeFile), "gbk" );
            //第三步：将文档的下一行数据赋值给lineData，并判断是否为空，若不为空则输出
            for(int i=1;i<result.size();i++){
                //调用write的方法将字符串写到流中
            	out.write(result.get(i));
            	out.write("\r\n");
            }
 
            //使用缓冲区的刷新方法将数据刷到目的地中
            out.flush();
            //关闭缓冲区，缓冲区没有调用系统底层资源，真正调用底层资源的是FileWriter对象，缓冲区仅仅是一个提高效率的作用
            //因此，此处的close()方法关闭的是被缓存的流对象
            out.close();
        }catch (FileNotFoundException e){
            System.out.println("没有找到指定文件");
        }catch (IOException e){
            System.out.println("文件读写出错");
        }
	}

	//该方法用于服务器文件和excel中文件做匹配。
	//服务器导出文件 列表的方法
	public static void main(String args[]) throws IOException {
		ExcelCompare e = new ExcelCompare();
		List<String> pdfresult = e.getText("C:\\Users\\huibi\\Desktop\\pdf1111.txt");
//		List<String> jpgresult = e.getText("C:\\Users\\huibi\\Documents\\jpg.txt");
//		List<String> pngresult = e.getText("C:\\Users\\huibi\\Documents\\png.txt");

//		pdfresult.addAll(jpgresult);
//		pdfresult.addAll(pngresult);

//		List<String> contractCodeTxt = new ArrayList<String>();
//		System.out.println("输出无法匹配合同号的文件");
//		for (String s : pdfresult) {
//			String[] key = s.split("/");
//			String fileName = key[key.length - 1];
//			String contractCode = "";
//			for (int i = 0; i < fileName.length(); i++) {
//				if (e.checkname(fileName.substring(i, i + 1))) {
//					break;
//				} else {
//					contractCode += fileName.substring(i, i + 1);
//				}
//			}
//
//			contractCode = contractCode.replaceAll("_", "");
//			contractCode = contractCode.replaceAll("_", "");
//			
//			if (StringUtils.isEmpty(contractCode)) {
//				System.out.println(s);
//			} else {
//				contractCodeTxt.add(contractCode);
//			}
//		}
		
		List<String> excelCode = e.getExcel("C:\\Users\\huibi\\Desktop\\shdr20231111.xlsx");
		List<String> result = new ArrayList<String>();
		System.out.println("excel中有，文件未找到");
		e.findBinA(excelCode, pdfresult, result);
		
		System.out.println("文件中有，excel未找到");
		e.findAinB(excelCode, pdfresult, result);
		
		e.writeToCsv("C:\\Users\\huibi\\Desktop\\result.csv", result);
//		System.out.println("文件有，excel中未找到");
//		e.showDifferent(contractCodeTxt,excelCode );
	}
}
