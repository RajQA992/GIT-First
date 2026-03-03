package automationpractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RedBus {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.redbus.in/");
		  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		  
		  WebElement frominput = wait.until(ExpectedConditions.elementToBeClickable(By.id("srcinput")));
		  frominput.clear();
		  frominput.sendKeys("kashmiri");
		  
		  WebElement kashmiriGateOption = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("//div[text()='Kashmiri Gate']")
	                ));

	        kashmiriGateOption.click();
	        
	        driver.findElement(By.id("destinput")).sendKeys("Musso");
	        WebElement Dist = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='Mussoorie']")));
	        Dist.click();
	        driver.findElement(By.xpath("//div[contains(@class,'dateInputWrapper')]")).click();
	        
	        WebElement Next= wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//i[contains(@aria-label,'Next month, March 2026')]")));
	       Next.click();
	       WebElement Date = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(@aria-label,'March 15')]")));
	       Date.click();
	    
	     
	       
	
	
		
	}
	
	
		
	}


