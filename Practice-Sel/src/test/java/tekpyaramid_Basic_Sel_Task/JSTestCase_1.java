package tekpyaramid_Basic_Sel_Task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JSTestCase_1
{
	public static void main(String[] args)
	{
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		WebElement element = driver.findElement(By.id("small-searchterms"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
//		For JS Sendkeys Operations
		js.executeScript("arguments[0].value='books'",element);
		WebElement search = driver.findElement(By.xpath("//input[@value='Search']"));
		
//		For JS Click Operations
		js.executeScript("arguments[0].click()", search);
		
		
		
	}

}
