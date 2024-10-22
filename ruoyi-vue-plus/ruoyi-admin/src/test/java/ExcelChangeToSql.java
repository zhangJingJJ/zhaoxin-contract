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

public class ExcelChangeToSql {

	/*
	 * 
	 * 从excel中读取所有的合同编号
	 */
	public List<String> getExcel(String filePath) {
		List<String> result = new ArrayList<String>();
        InputStream fis = null;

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
                
                Cell remarksCell = row.getCell(10);
                String remark = remarksCell.getStringCellValue();
                //result.add(contractCode);
                String sql = "update contract_draft set remarks='"+remark+"' where contract_code = '"+contractCode+"';";
                if(sql.contains("\n")) {
                	sql = sql.replaceAll("\n", "\\\\n");
                	sql = sql.replaceAll("\r", "\\\\r");
                }
                System.out.println(sql);
                result.add(sql);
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
		ExcelChangeToSql e = new ExcelChangeToSql();
        System.out.println("输出excel匹配结果");
		List<String> excelCode = e.getExcel("C:\\Users\\huibi\\Desktop\\上海导入数据\\导入合同摘要\\import2.xlsx");
		List<String> excelCode2 = e.getExcel("C:\\Users\\huibi\\Desktop\\上海导入数据\\导入合同摘要\\import3.xlsx");
		List<String> excelCode3 = e.getExcel("C:\\Users\\huibi\\Desktop\\上海导入数据\\导入合同摘要\\import4.xlsx");
		excelCode.addAll(excelCode2);
		excelCode.addAll(excelCode3);
		e.writeToCsv("C:\\Users\\huibi\\Desktop\\sql.csv", excelCode);
	}
}
