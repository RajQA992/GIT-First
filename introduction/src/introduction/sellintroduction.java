package introduction;
import java.io.File;
import java.io.IOException;
import java.util.logging.FileHandler;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class sellintroduction implements WebDriver {

	public static void main(String[] args) throws IOException {
		
		// TODO Auto-generated method stub
		//WebDriver driver = new ChromeDriver();
		
		WebDriver driver = new FirefoxDriver();

		driver.get("https://google.com");
		driver.get("https://rahulshettyacademy.com/#/index");
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src, new File("D:\\test\\screenshot.png"));;
		
          
	}

}
