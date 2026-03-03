package Introductioncodestepbystep;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class SeleniumCode2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	
		driver.get("https://google.com");
		driver.get("https://rahulshettyacademy.com/locatorspractice/");

	String name="Rahul";
	driver.findElement(By.id("inputUsername" )).sendKeys(name);
	driver.findElement(By.name("inputPassword")).sendKeys("rahulshettyacademy");
	driver.findElement(By.xpath("//input[@id='chkboxOne']")).click();
	driver.findElement(By.xpath("//input[@id='chkboxTwo']")).click();
	driver.findElement(By.cssSelector(".submit.signInBtn")).click();
	Thread.sleep(2000);
	driver.findElement(By.tagName("P")).getText();
	System.out.println(driver.findElement(By.tagName("P")).getText());
	Assert.assertEquals(driver.findElement(By.tagName("P")).getText(),"You are successfully logged in.");
	driver.findElement(By.cssSelector("div[class='login-container'] h2")).getText();
	Assert.assertEquals(driver.findElement(By.cssSelector("div[class='login-container'] h2")).getText(),"Hello "+name+",");  //lecture 41
	driver.findElement(By.xpath("//button[text()='Log Out']")).click();
	driver.close();  //lecture 42
	  
	
		
		
	}

}
