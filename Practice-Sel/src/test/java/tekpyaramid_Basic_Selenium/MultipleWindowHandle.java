package tekpyaramid_Basic_Selenium;

import java.time.Duration;
import java.util.Set;

import javax.swing.Action;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MultipleWindowHandle 
{
	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.name("q")).sendKeys("iphone",Keys.ENTER);
		driver.findElement(By.partialLinkText("Apple iPhone 17 (Black, 256 GB)")).click();
		String parent = driver.getWindowHandle();
		Set<String> ids = driver.getWindowHandles();
		for(String id:ids)
		{
			driver.switchTo().window(id);
			if(!id.equals(parent))
				break;
		}
		driver.findElement(By.xpath("//div[@class='css-g5y9jx' and @style='transform: translateY(0px) scale(1);']")).click();
		
		driver.switchTo().window(parent);
		Actions act= new Actions(driver);
		WebElement db = driver.findElement(By.name("q"));
		act.doubleClick(db).sendKeys("oneplus",Keys.ENTER).perform();
		driver.findElement(By.xpath("(//a[@title='OnePlus N6 5G (Midnight Green, 128 GB)'])[2]")).click();
		String parent1= driver.getWindowHandle();
		Set<String> child = driver.getWindowHandles();
		for(String ids1:child)
		{
			driver.switchTo().window(ids1);
			if(!ids1.equals(parent1))
			{
				
			}
				
		}
		driver.findElement(By.xpath("//div[@class='css-g5y9jx' and @style='transform: translateY(0px) scale(1);']")).click();
		driver.findElement(By.xpath("//a[@title='Cart']")).click();
		WebElement price1 = driver.findElement(By.xpath("//div[text()='₹93,100 ']"));
		WebElement price2 = driver.findElement(By.xpath("//div[text()='₹26,399 ']"));
		
		
		
		System.out.println(price1.getText());
		
		String pricestring1 = price1.getText();
		String pricestring2 = price2.getText();
		
		
		pricestring1=pricestring1.replace("₹","");
		pricestring1=pricestring1.replace(",","");
		pricestring1=pricestring1.trim();
		
		int num1 = Integer.parseInt(pricestring1);
		
		System.out.println(num1);
		System.out.println(price2.getText());
		
		pricestring2=pricestring2.replace("₹","");
		pricestring2=pricestring2.replace(",","");
		pricestring2=pricestring2.trim();
		
		int num2 = Integer.parseInt(pricestring2);
		System.out.println(num2);
		
		
		WebElement discountPrice = driver.findElement(By.xpath("//div[text()='₹428 ']"));
		
		String DiscountAmount = discountPrice.getText();
		System.out.println(discountPrice.getText());
		DiscountAmount=DiscountAmount.replace("₹", ""); 
		DiscountAmount=DiscountAmount.replace(",", ""); 
		DiscountAmount=DiscountAmount.trim();
		int num3 = Integer.parseInt(DiscountAmount);
		int Actual_Price = num1+num2+num3;
		
		
		
WebElement mainPrice = driver.findElement(By.xpath("//div[text()='₹1,19,927 ']"));
		
		String mainAmount = mainPrice.getText();
		System.out.println(discountPrice.getText());
		mainAmount=mainAmount.replace("₹", ""); 
		mainAmount=mainAmount.replace(",", ""); 
		mainAmount=mainAmount.trim();
		int num4 = Integer.parseInt(mainAmount);
	if(Actual_Price==num4) {
		System.out.println("True");
	}
	else {
		System.out.println("False");
	}
		
		
		
		
		
		

		
		
		System.out.println("done");
	}

}
