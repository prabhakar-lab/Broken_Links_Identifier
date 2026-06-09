package utils;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.xmlbeans.impl.xb.xsdschema.Public;

import java.io.FileOutputStream;
import java.security.PrivateKey;

public class ExcelUtils {

    private static Workbook workbook=new XSSFWorkbook();
    private static Sheet sheet=workbook.createSheet("Broken Links");
    private static int rowNum=1;

    static {
        Row header=sheet.createRow(0);
        header.createCell(0).setCellValue("URL");
        header.createCell(1).setCellValue("Status Code");
        header.createCell(2).setCellValue("Result");
    }

    public static synchronized void writeResult(String url, int statusCode){
        Row row=sheet.createRow(rowNum++);
        row.createCell(0).setCellValue(url);
        row.createCell(1).setCellValue(statusCode);
        row.createCell(2).setCellValue(statusCode>=400 ? "BROKEN" : "WORKING");

    }

    public static void saveReport(){
        try{

            FileOutputStream fos = new FileOutputStream("LinkReport.xlsx");
            workbook.write(fos);
            fos.close();
            workbook.close();

        }
        catch(Exception e){
            e.printStackTrace();
        }

    }
}
