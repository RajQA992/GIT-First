package Introductioncodestepbystep;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SeleniumCode8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		WebDriver driver = new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

		driver.get("https://www.amazon.com/");
		Actions a = new Actions(driver);
		
		WebElement move = wait.until(
		        ExpectedConditions.visibilityOfElementLocated(
		                By.id("nav-link-accountList")
		        )
		);
	
		

		//enter text in capital
		a.moveToElement(driver.findElement(By.id("twotabsearchtextbox"))).click().keyDown(Keys.SHIFT).sendKeys("hello").doubleClick().build().perform();
		
		//moves to specific element & right click
		a.moveToElement(move).contextClick().build().perform();
		
		//lecture 88
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
