package Introductioncodestepbystep;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Assignment3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		driver.findElement(By.id("username")).sendKeys("rahulshettyacademy");
		driver.findElement(By.id("password")).sendKeys("Learning@830$3mK2");
		driver.findElement(By.cssSelector("input[value='user']")).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".btn.btn-success"))).click();

		WebElement StaticDropdown = driver.findElement(By.cssSelector(".form-control[data-style='btn-info']"));
		Select dropdown = new Select(StaticDropdown);
		dropdown.selectByVisibleText("Consultant");
		driver.findElement(By.id("terms")).click();
		driver.findElement(By.id("signInBtn")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".nav-link.btn.btn-primary")));

		List<WebElement> items = driver.findElements(By.cssSelector(".btn.btn-info"));

		for (int i = 0; i < items.size(); i++)

		{

			items.get(i).click();

		}
///lecture 82
	}

}
