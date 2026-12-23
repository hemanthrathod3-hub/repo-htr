package tekpyaramid_Basic_Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Tooltip_Program 
{
	public static void main(String[] args) 
	{
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
		driver.get("https://www.flipkart.com/");
		
		String attributeName = driver.findElement(By.name("q")).getAttribute("title");
		System.out.println(attributeName);
		
	}

}
