package tekpyramid_Advance_Sel_DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DDT_Basic_CommonData 
{
	public static void main(String[] args) throws Exception 
	{
		
		FileInputStream fis= new FileInputStream("./TestData/CommonData.properties");
		Properties pobj= new Properties();
		pobj.load(fis);
		String URL = pobj.getProperty("url");
		String UN = pobj.getProperty("username");
		String PW = pobj.getProperty("password");
		
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(URL);
		
//		http://49.249.29.4:8888/ ....>Vtiger
//		https://demowebshop.tricentis.com/  ..>demowebshop
		
		

		
	}

}
