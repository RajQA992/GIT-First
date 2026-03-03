package introduction;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AutomationPractise {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Wait until account list is visible
		WebElement ele = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nav-link-accountList")));
		Actions action = new Actions(driver);
		action.moveToElement(ele).pause(Duration.ofSeconds(2)).perform();
		driver.findElement(By.className("nav-action-inner")).click();

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[type='email']")))
				.sendKeys("7042276546");
		driver.findElement(By.xpath("//input[@type='submit']")).click();

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='password']")))
				.sendKeys("Rajneha@2020");
		driver.findElement(By.id("signInSubmit")).click();    //signin in amazon
		 wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox"))).sendKeys("dell keyboard");
		 
		
		 //wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@aria-label='dell keyboard and mouse']"))).click();
		 
		 wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'s-suggestion') and contains(@aria-label,'dell keyboard and mouse')][1]"))).click();	        
		
				
		 
	}

}
