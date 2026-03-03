package Introductioncodestepbystep;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SeleniumCode7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));   //implicit wait lecture 79
		int j=0;
		
		//driver.manage().window().maximize();
		
		
		
		String[] itemsNeeded = {"Cucumber", "Brocolli", "Beans", "Potato"}; 
		driver.get("https://rahulshettyacademy.com/seleniumPractise/");
		List<WebElement> products= driver.findElements(By.cssSelector("h4.product-name"));
		
		
		for (int i=0; i<products.size();i++)
		{
			String[] name= products.get(i).getText().split("-");
			String formattedName=name[0].trim();
			//check whether name you extract is present in array or not
			//convert array into array list
			
			List<String> itemsNeededList = Arrays.asList(itemsNeeded);
			// Create a WebDriverWait instance
			
			
			if(itemsNeededList.contains(formattedName))
			{
				j++;
				//click to add on cart
				driver.findElements(By.cssSelector(".product-action button")).get(i).click();
				//3 times
				
				if(j==itemsNeeded.length) 
					{
					break;
					}
				
			}
			
			
		}
		driver.findElement(By.cssSelector("img[alt='Cart']")).click();
		driver.findElement(By.xpath("//button[text()='PROCEED TO CHECKOUT']")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".promoCode")));     //explict wait
		driver.findElement(By.cssSelector(".promoCode")).sendKeys("rahulshettyacademy");
		driver.findElement(By.cssSelector(".promoBtn")).click();
		//explict wait
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".promoInfo")));    //explict wait
		
		
		System.out.println(driver.findElement(By.cssSelector(".promoInfo")).getText());    //lecture 79
		driver.findElement(By.xpath("//button[text()='Place Order']")).click();
		driver.findElement(By.cssSelector("option[value='India']")).click();
		
		
	}
}
//added list items code  //lecture 75
	
