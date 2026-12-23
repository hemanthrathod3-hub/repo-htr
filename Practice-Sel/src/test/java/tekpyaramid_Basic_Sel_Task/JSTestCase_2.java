package tekpyaramid_Basic_Sel_Task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JSTestCase_2 
{
	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		
//		For scrollBy() option
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,500)");
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(0,100)");
		
		Thread.sleep(3000);
		
//		For scrollTo() option
		js.executeScript("scrollTo(0,200)");
		Thread.sleep(2000);
		js.executeScript("scrollTo(0,500)");
		
		Thread.sleep(2000);
		
//		For scrollIntoView true
		WebElement intoviewtrue = driver.findElement(By.linkText("Facebook"));
		js.executeScript("arguments[0].scrollIntoView(true)", intoviewtrue);
		
		Thread.sleep(3000);
//		For scrollIntoView false
		WebElement intoviewfalse = driver.findElement(By.partialLinkText("Gift Cards"));
		js.executeScript("arguments[0].scrollIntoView(false)", intoviewfalse);
		
//		For Disable Element
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.findElement(By.xpath("//li[text()='Disabled']")).click();
		WebElement dis = driver.findElement(By.id("name"));
		js.executeScript("arguments[0].removeAttribute('disabled')", dis);
		js.executeScript("arguments[0].value='tek'", dis);
		
	}

}
