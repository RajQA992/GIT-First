package Introductioncodestepbystep;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumCode1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	
		driver.get("https://google.com");
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
	driver.findElement(By.id("inputUsername" )).sendKeys("Rahul");
	driver.findElement(By.name("inputPassword")).sendKeys("Password");
	driver.findElement(By.className("signInBtn")).click();
	System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
	driver.findElement(By.linkText("Forgot your password?")).click();
	Thread.sleep(2000);
	driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("john"); // till lecture 36
	driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("john");
	driver.findElement(By.xpath("//input[@placeholder='Phone Number']")).sendKeys("johnsra@.com");
	driver.findElement(By.xpath("//form/input[3]")).sendKeys("123456");
	driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
	System.out.println(driver.findElement(By.cssSelector("form p")).getText());
	driver.findElement(By.cssSelector(".go-to-login-btn")).click();
	Thread.sleep(2000);
	driver.findElement(By.id("inputUsername" )).sendKeys("Rahul");
	driver.findElement(By.name("inputPassword")).sendKeys("rahulshettyacademy");
	driver.findElement(By.xpath("//input[@id='chkboxOne']")).click();
	driver.findElement(By.xpath("//input[@id='chkboxTwo']")).click();
	driver.findElement(By.cssSelector(".submit.signInBtn")).click();
	
	
	
	
	
	
	
	
	
	
	

		
		
		
		
	}

}
