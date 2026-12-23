package tekpyaramid_Basic_Selenium;


import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Set;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class IphoneScreenShot 
{
	public static void main(String[] args) throws InterruptedException, IOException 
	{
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(3000);
		driver.findElement(By.name("q")).sendKeys("iphone",Keys.ENTER);
		driver.findElement(By.partialLinkText("Apple iPhone 17 (Lavender, 256 GB)")).click();
		
		String parentid = driver.getWindowHandle();
		Set<String> child = driver.getWindowHandles();
		for(String id:child)
		{
			driver.switchTo().window(id);
			if(!id.equals(parentid))
				break;
				
		}
		driver.findElement(By.xpath("//div[@class='css-g5y9jx' and @style='transform: translateY(0px) scale(1);']")).click();
		//screenshot for addToCart
//		TakesScreenshot ts=  (TakesScreenshot) driver;
//		File temp = ts.getScreenshotAs(OutputType.FILE);
//		File perm= new File("./ScreenShots/addcartflipcart.png");
//		FileHandler.copy(temp, perm);
		driver.findElement(By.xpath("//div[@class='css-g5y9jx' and @style='transform: translateY(0px) scale(1);']")).click();
		
		driver.findElement(By.xpath("//div[@class='css-g5y9jx r-13awgt0 r-18u37iz r-15ysp7h r-1awozwy r-1777fci']")).click();
		driver.findElement(By.xpath("//div[text()='3 ']")).click();
		
		//Screenshot for quantity
//		TakesScreenshot ts=  (TakesScreenshot) driver;
//		File temp = ts.getScreenshotAs(OutputType.FILE);
//		File perm= new File("./ScreenShots/quantity3.png");
//		FileHandler.copy(temp, perm);
		
		driver.findElement(By.xpath("(//div[@class='css-g5y9jx r-1awozwy r-1pz39u2 r-13awgt0 r-18u37iz r-195d4m8 r-1777fci'])[2]")).click();
		//Screenshot for remove option
		TakesScreenshot ts=  (TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File perm= new File("./ScreenShots/removCartProduct.png");
		FileHandler.copy(temp, perm);
		
		
	}

}
