package tekpyaramid_Basic_Sel_Task;

import java.time.Duration;

import org.jspecify.annotations.NonNull;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class JSTestCase_3_Shadowroot 
{
	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com/ui/shadow?sublist=0");
		
//		For ShadowRoot Open
		WebElement shadowHost = driver.findElement(By.xpath("(//div[@class='my-3'])[1]"));
		SearchContext shadowRoot1 = shadowHost.getShadowRoot();
		shadowRoot1.findElement(By.cssSelector("input[placeholder='Enter your username']")).sendKeys("Harsh");
		
		Thread.sleep(3000);
		
//		For ShadowRoot Close
		driver.findElement(By.linkText("Close Shadow Root")).click();
		@NonNull
		WebElement logInText = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//h1[text()='Login']")));
		Actions act= new Actions(driver);
		act.click(logInText).sendKeys(Keys.TAB).perform();
		//for enter text
		act.sendKeys("Pune").perform();
	}

}
