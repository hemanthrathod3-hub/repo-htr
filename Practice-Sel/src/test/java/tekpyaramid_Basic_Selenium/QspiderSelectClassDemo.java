package tekpyaramid_Basic_Selenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class QspiderSelectClassDemo 
{
	public static void main(String [] args) throws InterruptedException
	{
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com/ui/dropdown?sublist=0");
		
		WebElement code = driver.findElement(By.id("country_code"));
		
		//For Country Code
		Select s= new Select(code);
		s.selectByIndex(1);
		Thread.sleep(2000);
		s.selectByValue("+44");
		Thread.sleep(2000);
		s.selectByVisibleText("+14");
		Thread.sleep(2000);
		
		System.out.println("For Country Code");
	    String Firsttext = s.getFirstSelectedOption().getText();
		System.out.println(Firsttext);
		
		//For AllText get
		List<WebElement> Alloptions = s.getOptions();
		for(WebElement AllText:Alloptions)
		{
			System.out.println(AllText.getText());
		}
		System.out.println(s.isMultiple());
		
		Thread.sleep(2000);
		
		WebElement country = driver.findElement(By.id("select3"));
		//For Country
		Select s1= new Select(country);
		s1.selectByIndex(5);
		Thread.sleep(2000);
		s1.selectByValue("Germany");
		Thread.sleep(2000);
		s1.selectByVisibleText("India");
		
		System.out.println("For Country");
		
		System.out.println(s1.isMultiple());
		System.out.println(s1.getFirstSelectedOption());
		List<WebElement> desh = s1.getOptions();
		for(WebElement Allcountry:desh)
		{
			System.out.println(Allcountry.getText());
		}
		
		
		Thread.sleep(2000);
		
		WebElement state = driver.findElement(By.id("select5"));
		//For State
		Select s2= new Select(state);
		s2.selectByIndex(4);
		Thread.sleep(2000);
		s2.selectByValue("Himachal Pradesh");
		Thread.sleep(2000);
		s2.selectByVisibleText("Madhya Pradesh");
		Thread.sleep(2000);
		
		System.out.println("For States");
		
		System.out.println(s2.getFirstSelectedOption());
		System.out.println(s2.isMultiple());
		List<WebElement> states = s2.getOptions();
		for(WebElement Allstates:states)
		{
			System.out.println(Allstates.getText());
		}
		
		WebElement city = driver.findElement(By.xpath("//label[@for='cities']/following-sibling::select"));
		//For City
		Select s3= new Select(city);
		s3.selectByIndex(6);
		Thread.sleep(2000);
		s3.selectByValue("Burhanpur");
		Thread.sleep(2000);
		s3.selectByVisibleText("Barwani");
		
		System.out.println("For Cities");
		System.out.println(s3.getFirstSelectedOption());
		System.out.println(s3.isMultiple());
		List<WebElement> cities = s3.getOptions();
		for(WebElement Allcities:cities)
		{
			System.out.println(Allcities.getText());
		}
		
		

		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
