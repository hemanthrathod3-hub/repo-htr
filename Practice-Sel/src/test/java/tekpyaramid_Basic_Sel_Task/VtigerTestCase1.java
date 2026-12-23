package tekpyaramid_Basic_Sel_Task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class VtigerTestCase1 
{
	public static void main(String[] args) 
	{
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://49.249.29.4:8888/");
		driver.findElement(By.name("user_name")).sendKeys("admin");
		driver.findElement(By.name("user_password")).sendKeys("admin");
		driver.findElement(By.id("submitButton")).click();
		driver.findElement(By.linkText("Organizations")).click();
		driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();
		
		driver.findElement(By.name("accountname")).sendKeys("TestCase_4545");
		WebElement industry = driver.findElement(By.name("industry"));
		Select s= new Select(industry);
		s.selectByValue("Technology");
		
		WebElement accounttype = driver.findElement(By.name("accounttype"));
		Select s1= new Select(accounttype);
		s1.selectByIndex(1);
		
		WebElement rating = driver.findElement(By.name("rating"));
		Select s2= new Select(rating);
		s2.selectByValue("Active");
		
		driver.findElement(By.name("button")).click();
		WebElement name = driver.findElement(By.className("dvHeaderText"));
		String nametext = name.getText();
		
		String actualname="TestCase_4545";
		if(nametext.contains(actualname))
		{
			System.out.println("Verification Complete");
		}
		else
		{
			System.out.println("verification Failed");
		}
		
//		WebElement usericon = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
//		Actions act= new Actions(driver);
//		act.moveToElement(usericon).click().perform();
//		driver.findElement(By.linkText("Sign Out")).click();
		
	}

}
