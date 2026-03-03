package Introductioncodestepbystep;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class assignment2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
     	driver.get("https://rahulshettyacademy.com/angularpractice/");
     	driver.findElement(By.name("name")).sendKeys("reeta");
     	driver.findElement(By.name("email")).sendKeys("Retta@gmail.com");
     	driver.findElement(By.cssSelector("#exampleInputPassword1")).sendKeys("rahul");
     	driver.findElement(By.id("exampleCheck1")).click();
     	//driver.findElement(By.id("exampleFormControlSelect1")).click();
     	 WebElement staticDropdown = driver.findElement(By.id("exampleFormControlSelect1"));   //static dropdown
 		Select dropdown =new Select(staticDropdown);
 		dropdown.selectByVisibleText("Female");
 		driver.findElement(By.name("inlineRadioOptions")).click();
 		driver.findElement(By.name("bday")).sendKeys("01021994");
 		driver.findElement(By.cssSelector(".btn.btn.btn-success")).click();
 		//driver.findElement(By.cssSelector(".alert.alert-success.alert-dismissible")).getText();
 		System.out.println(driver.findElement(By.cssSelector(".alert.alert-success.alert-dismissible")).getText());
 	
     	
		
		
		
	}

}
