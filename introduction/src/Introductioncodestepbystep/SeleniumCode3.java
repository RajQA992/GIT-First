package Introductioncodestepbystep;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;

public class SeleniumCode3 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
	//	WebDriver driver = new FirefoxDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		String password = getPassword(driver);
		
	
		driver.get("https://google.com");
		driver.get("https://rahulshettyacademy.com/locatorspractice/");

	String name="Rahul";
	driver.findElement(By.id("inputUsername" )).sendKeys(name);
	driver.findElement(By.name("inputPassword")).sendKeys(password);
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

	public static String getPassword(WebDriver driver) throws InterruptedException
	{
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.linkText("Forgot your password?")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
		String passwordText=driver.findElement(By.cssSelector("form p")).getText();
		////Please use temporary password 'rahulshettyacademy' to Login.
		
		String[] passwordArray = passwordText.split("'");
		String password = passwordArray[1].split("'")[0];
		return password;
		
		//0th index-Please use temporary password
		//1st index-rahulshettyacademy' to Login.
		
		///0th index-rahulshettyacademy
		//to Login.
		//lecture 43
	}
	
}
