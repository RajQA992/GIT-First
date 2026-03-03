package automationpractice;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RedBus2 {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.redbus.in/");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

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

      

        // Open Calendar
        WebElement datePicker = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[contains(@class,'dateInputWrapper')]")));
        datePicker.click();
// udemy code 
        while (true) {

            WebElement header = wait.until(

                ExpectedConditions.visibilityOfElementLocated(

                    By.xpath("//i[contains(@class,'icon icon-arrow arrow')][2]")

                )

            );

            String ariaValue = header.getAttribute("aria-label");  
         // Example: "Next month, March 2026"

         if (ariaValue.contains("March 2026")) {
        	 header.click();
        	 break;
         }

            // click generic NEXT arrow (not month-specific)
            WebElement Next = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//i[contains(@class,'icon icon-arrow arrow')][2]")));
  		  Next.click();
        }
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//span[text()='15']")))
                    .click();

        
    }
}
