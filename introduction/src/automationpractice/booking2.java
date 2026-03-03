package automationpractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class booking2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.booking.com/");
		driver.manage().window().maximize();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement closeButton = wait.until(
		        ExpectedConditions.elementToBeClickable(
		                By.xpath("//button[@aria-label='Dismiss sign-in info.']")
		        )
		);
		closeButton.click();

		wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//button[@data-testid='occupancy-config']")
		));

		driver.findElement(By.xpath("//button[@data-testid='occupancy-config']")).click();

		Thread.sleep(3000);

		WebElement adultCount = driver.findElement(
		        By.xpath("//*[@data-testid='occupancy-popup']/div/div[1]/div[2]/button[2]")
		);

		// Increase adults to 5
		int target = 5;

		By adultValue = By.xpath("//input[@id='group_adults']");

		// wait.until(ExpectedConditions.visibilityOfElementLocated(adultValue));

		while (Integer.parseInt(driver.findElement(adultValue).getAttribute("value")) < target) {

		    By plusButton = By.xpath(
		            "//*[@data-testid='occupancy-popup']/div/div[1]/div[2]/button[2]"
		    );

		    wait.until(ExpectedConditions.elementToBeClickable(plusButton)).click();
		}
		
		
	}

}
