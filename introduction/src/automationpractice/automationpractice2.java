package automationpractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class automationpractice2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

// Get total pagination buttons
		
		List<WebElement> pages = driver.findElements(By.xpath("//ul[@id='pagination']/li/a"));
		int totalpageSize = pages.size();

		for (int p = 1; p <= totalpageSize; p++) {
			
			// Click on page number
			
			driver.findElement(By.xpath("//ul[@id='pagination']/li[" + p + "]/a")).click();

			wait.until(
					ExpectedConditions.visibilityOfElementLocated((By.xpath("//table[@id='productTable']/tbody/tr"))));

			// Get all rows of current page table

			List<WebElement> rows = driver.findElements(By.xpath("//table[@id='productTable']/tbody/tr"));

			for (int r = 1; r <= rows.size(); r++) {
				String name = driver.findElement(By.xpath("//table[@id='productTable']/tbody/tr[" + r + "]/td[2]"))
						.getText();

				String Price = driver.findElement(By.xpath("//table[@id='productTable']/tbody/tr[" + r + "]/td[3]"))
						.getText();

				WebElement Checkbox = driver
						.findElement(By.xpath("//table[@id='productTable']/tbody/tr[" + r + "]/td/input"));
				if (!Checkbox.isSelected()) {
					Checkbox.click();
				}

				System.out.println("Product Name: " + name + " | Price: " + Price);
			}

		}

	}

}
