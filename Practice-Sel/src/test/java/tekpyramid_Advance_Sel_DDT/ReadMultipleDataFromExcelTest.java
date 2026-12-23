package tekpyramid_Advance_Sel_DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadMultipleDataFromExcelTest 
{
	public static void main(String[] args) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis= new FileInputStream("D:\\softwere testing notes\\testScriptdata.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("Sheet1");
		
		int rowcount = sh.getLastRowNum();
		for(int i=0;i<=rowcount;i++)
		{
			
		  String coloumndata1 =sh.getRow(i).getCell(0).toString();
		  String coloumndata2 =sh.getRow(i).getCell(1).toString();
		 

		 
		  System.out.println(coloumndata1+"  "+coloumndata2);
		}
		
		
	}

}
