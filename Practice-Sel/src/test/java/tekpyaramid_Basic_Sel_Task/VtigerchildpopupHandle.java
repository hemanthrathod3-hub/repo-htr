package tekpyaramid_Basic_Sel_Task;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class VtigerchildpopupHandle 
{
	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://49.249.29.4:8888/");
		driver.findElement(By.name("user_name")).sendKeys("admin");
		driver.findElement(By.name("user_password")).sendKeys("admin");
		driver.findElement(By.id("submitButton")).click();
		driver.findElement(By.linkText("Contacts")).click();
		driver.findElement(By.xpath("//img[@alt='Create Contact...']")).click();
		driver.findElement(By.name("firstname")).sendKeys("Harshal");
		driver.findElement(By.name("lastname")).sendKeys("Chaudhari");
		driver.findElement(By.xpath("(//img[@language='javascript'])[1]")).click();
		
		String parent = driver.getWindowHandle();
		Set<String> child = driver.getWindowHandles();
		
		for(String id:child)
		{
			if(!id.equals(parent))
			{
				
				driver.switchTo().window(id);
				break;
			}
		}
		
		driver.manage().window().maximize();
		driver.findElement(By.id("search_txt")).sendKeys("TestCase_4545",Keys.ENTER);
		Thread.sleep(4000);
		driver.findElement(By.id("1")).click();
		driver.switchTo().window(parent);
		driver.findElement(By.name("button")).click();

		
	}

}
