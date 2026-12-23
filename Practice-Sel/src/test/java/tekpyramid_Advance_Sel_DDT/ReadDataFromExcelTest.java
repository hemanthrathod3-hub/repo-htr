package tekpyramid_Advance_Sel_DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromExcelTest 
{
	public static void main(String[] args) throws EncryptedDocumentException, IOException 
	{
		
//		1.Get the excel path location & java object of the physical Excel file
		FileInputStream fis= new FileInputStream("D:\\softwere testing notes\\testScriptdata.xlsx");
		
//		2.open WorkBook in read mode
		Workbook wb = WorkbookFactory.create(fis);
		
//		3.get the control of the "org" sheet
		Sheet sh = wb.getSheet("org");
		
//		4.get the control the "1st" row
		Row row=sh.getRow(1);
		
//		5.get the control of the "2nd" cell and read the string data
		Cell cel =row.getCell(3);
		String data = cel.toString();
		System.out.println(data);
		
//		6.close WorkBook
		wb.close();
		
		
		
		
		
		
		
		
		
		
	}

}
