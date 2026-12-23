package tekpyramid_Advance_Sel_DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataBasedOnConditionTest {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {

		String expectedTestId="tc_03";
		String data1="";
		String data2="";
		String data3="";
		boolean flag=false;
		FileInputStream fis= new FileInputStream("D:\\softwere testing notes\\testScriptdata.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("org");
		
		int rowCount = sh.getLastRowNum();
		for(int i=0;i<=rowCount;i++)
		{
			String data="";
			try {
				 data = sh.getRow(i).getCell(0).toString();
				 if(data.equals(expectedTestId))
				 {
					 flag=true;
					 data1 = sh.getRow(i).getCell(1).toString();
					 data2 = sh.getRow(i).getCell(2).toString();
					 data3 = sh.getRow(i).getCell(3).toString();
				 }
				
			}
			catch (Exception e)
			{
				
			}	
		}
		if(flag==true)
		{
			System.out.println(data1);
			System.out.println(data2);
			System.out.println(data3);
		}
		else {
			System.out.println(expectedTestId+" is not Available");
		}
//		
//		
//		String expectedCond = "tc_03";
//		String s1 = "";
//		String s2 = "";
//		String s3 = "";
//		FileInputStream fis = new FileInputStream("D:\\softwere testing notes\\testScriptdata.xlsx");
//		Workbook wb = WorkbookFactory.create(fis);
//		Sheet sh = wb.getSheet("org");
//		int lastRowNum = sh.getLastRowNum();
//		for (int i = 1; i <= lastRowNum; i++) {
//
//			String data="";
//			try {
//				data=sh.getRow(i).getCell(0).toString();
//				if(data.equals(expectedCond))
//				{
//					 s1 = sh.getRow(i).getCell(1).toString();
//					 s2 = sh.getRow(i).getCell(2).toString();
//					 s3 = sh.getRow(i).getCell(3).toString();
//				}
//				
//			}
//			catch(Exception e){
//				
//			}
//			
//		}
//		System.out.println(s1);
//		System.out.println(s2);
//		System.out.println(s3);

	}

}
