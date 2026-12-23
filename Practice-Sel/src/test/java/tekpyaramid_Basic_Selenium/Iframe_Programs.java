package tekpyaramid_Basic_Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Iframe_Programs 
{
	public static void main(String[] args) 
	{
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
		driver.get("https://demoapps.qspiders.com/ui/frames/nestedWithMultiple?sublist=3");
		WebElement frame = driver.findElement(By.xpath("//iframe[@class='w-full h-96']"));
        driver.switchTo().frame(frame);
        String email = driver.findElement(By.xpath("//p[@class='para' and text()='Admin@gmail.com']")).getText();
        WebElement Frame2 = driver.findElement(By.xpath("//div[@class=\"form_container\"]/child::iframe"));
        driver.switchTo().frame(Frame2);
        driver.switchTo().frame(0);
        driver.findElement(By.id("email")).sendKeys(email);
        
        
	}

}
