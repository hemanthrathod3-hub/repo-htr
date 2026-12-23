package tekpyaramid_Basic_Sel_Task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RedbusJourney 
{
	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.redbus.in/");
		driver.findElement(By.id("srcinput")).sendKeys("mumbai");
		driver.findElement(By.xpath("(//div[text()='Mumbai' and @aria-label='Mumbai'])[1]")).click();
		driver.findElement(By.id("destinput")).sendKeys("bengaluru");
		driver.findElement(By.xpath("//div[@role='heading' and text()='Bengaluru (All Locations)']")).click();
		driver.findElement(By.xpath("//div[@aria-label='Select date of journey']")).click();
		driver.findElement(By.xpath("//span[text()='11']")).click();
		driver.findElement(By.xpath("//button[@aria-label='Search buses']")).click();
		String text = driver.findElement(By.xpath("//span[text()='66 buses']")).getText();
		Thread.sleep(3000);
		System.out.println(text);
		
		Actions act= new Actions(driver);
		WebElement seat = driver.findElement(By.xpath("//p[text()='8 Seats']"));
		act.scrollToElement(seat).perform();
		String seatempty = driver.findElement(By.xpath("//p[text()='8 Seats']")).getText();
		System.out.println(seatempty);

		
	}

}
