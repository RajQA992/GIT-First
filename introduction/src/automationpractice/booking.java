package automationpractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class booking {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.booking.com/");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		WebElement closeButton = wait.until(
		        ExpectedConditions.elementToBeClickable(
		                By.xpath("//button[@aria-label='Dismiss sign-in info.']")));
		 

		closeButton.click();
		driver.findElement(By.cssSelector(".b915b8dc0b")).sendKeys("Delhi");
		
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Delhi NCR, India']")));
		driver.findElement(By.xpath("//div[text()='Delhi NCR, India']")).click();
	//	driver.findElement(By.cssSelector(".fc70cba028.e1f1de0f5d")).click();
		driver.findElement(By.xpath("//span[@aria-label='Th 5 March 2026']")).click();
		driver.findElement(By.xpath("//span[@aria-label='We 8 April 2026']")).click();
//		driver.findElement(By.cssSelector(".fc70cba028.d62168fff1")).click();
		
//		WebElement plusButton = wait.until(
//		        ExpectedConditions.elementToBeClickable(
//		                By.xpath("//div[.//div[text()='Adults']]//button[2]")
//		        )
//		);
//		
//		plusButton.click();
		
		
		// Open guest dropdown

		driver.findElement(By.cssSelector("button[data-testid='occupancy-config']")).click();



		// Wait for Adults + button

		



		WebElement adultIncrease = wait.until(

		        ExpectedConditions.elementToBeClickable(

		                By.cssSelector("button[aria-label='Increase number of Adults']")

		        )

		);



		// Get current adults count

		WebElement adultCount = driver.findElement(

		        By.cssSelector("input[id='group_adults']")

		);



		int currentAdults = Integer.parseInt(adultCount.getAttribute("value"));



		// Increase until 5

		while (currentAdults < 5) {

		    adultIncrease.click();

		    currentAdults++;

		}
				
		
		
	}

}
