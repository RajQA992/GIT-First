package automationpractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class automationpractice1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");

		// Get total pagination buttons (1,2,3,4)

		List<WebElement> pages = driver.findElements(By.xpath("//ul[@id='pagination']/li/a"));
		int totalpages = pages.size();

		// Loop through each page
		for (int p = 1; p <= totalpages; p++) {

			// Click on page number
			driver.findElement(By.xpath("//ul[@id='pagination']/li[" + p + "]/a")).click();
			Thread.sleep(2000);

			// Get all rows of current page table
			List<WebElement> rows = driver.findElements(By.xpath("//div[@class='table-container']//tbody/tr"));

			
			
			 // Loop through each row
            for (int r = 1; r <= rows.size(); r++) {

                // Name column
                String name = driver.findElement(
                        By.xpath("//div[@class='table-container']//tbody/tr[" + r + "]/td[2]"))
                        .getText();
                // Price column
                String price = driver.findElement(
                        By.xpath("//div[@class='table-container']//tbody/tr[" + r + "]/td[3]"))
                        .getText();
                WebElement checkbox = driver.findElement(
                        By.xpath("//div[@class='table-container']//tbody/tr[" + r + "]/td[4]/input"));
                
             if (!checkbox.isSelected()) {
                   checkbox.click();
               }
                
                System.out.println("Product Name: " + name + " | Price: " + price);
		

	}

		}
		}
	}
	
