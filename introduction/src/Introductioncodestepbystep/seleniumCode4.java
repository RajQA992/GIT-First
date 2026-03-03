package Introductioncodestepbystep;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class seleniumCode4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		
//		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
//		driver.findElement(By.xpath("//header/div/button[1]/following::button[1]")).getText();
//		System.out.println(driver.findElement(By.xpath("//header/div/button[1]/following::button[1]")).getText());
		//lecture 461
		
		driver.manage().window().maximize();
		driver.get("https://www.google.com/webhp?tab=ww");
		driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/");
		driver.navigate().back();
		//lecture 48
		
		
		//https://rahulshettyacademy.com/AutomationPractice/
		//https://rahulshettyacademy.com/dropdownsPractise/
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
