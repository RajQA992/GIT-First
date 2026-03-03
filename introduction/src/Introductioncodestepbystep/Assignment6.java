package Introductioncodestepbystep;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class Assignment6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.findElement(By.id("checkBoxOption2")).click();
	//Q-1 click on option 2 check box and grab the text for selected checkbox
		
		
		String option2 = driver.findElement(By.xpath("//input[@id='checkBoxOption2']/parent::label")).getText();
		System.out.println(option2);
		
		//Q-2  dropdown option2 it should select from above step //enter step 2 label text in switch to alert example
		 WebElement staticDropdown = driver.findElement(By.id("dropdown-class-example"));
			Select dropdown =new Select(staticDropdown);
			dropdown.selectByVisibleText(option2);
			System.out.println(dropdown.getFirstSelectedOption().getText());
			
		
		//Q-3 enter step 2 label text in switch to alert example
			driver.findElement(By.id("name")).sendKeys(option2);
			driver.findElement(By.id("alertbtn")).click();
			
			Alert alert = driver.switchTo().alert();
			String alertText = alert.getText();
			System.out.println("Full Alert Text: " + alertText);
			String optionFromAlert = alertText.split(" ")[1].replace(",", "");
			System.out.println(optionFromAlert);
			
			alert.accept();
			
			//Asserts;-
			Assert.assertEquals(optionFromAlert, option2);
			System.out.println("ASSERT PASSED: Alert text matches checkbox value");
			       ;
		
		
		
	}

}
