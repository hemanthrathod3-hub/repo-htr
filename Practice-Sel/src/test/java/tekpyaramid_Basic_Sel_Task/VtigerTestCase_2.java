package tekpyaramid_Basic_Sel_Task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VtigerTestCase_2 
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
		driver.findElement(By.linkText("Contacts")).click();
		driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
		driver.findElement(By.name("firstname")).sendKeys("Harshal");
		driver.findElement(By.name("lastname")).sendKeys("Chaudhari");
		driver.findElement(By.xpath("(//img[@src='themes/softed/images/btnL3Calendar.gif'])[2]")).click();
		int year=2026;
		while(year>1997)
		{
			driver.findElement(By.xpath("//td[text()='«']")).click();
			System.out.println(year);
			year--;
		}
		
		String month="December,2026";
		while(true)
		{
			driver.findElement(By.xpath("//td[text()='‹'"));
			String displayYear = driver.findElement(By.xpath("//td[@class='day selected' and text()='18']")).getText();
			if(displayYear.contains(month))
			{
				break;
			}
			
		}
		driver.findElement(By.xpath("//td[text()='18']")).click();
		
	}

}
