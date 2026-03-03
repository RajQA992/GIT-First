package Introductioncodestepbystep;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class Lecture111 {

	public static void main(String[] args) throws IOException, URISyntaxException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		
		List <WebElement> links=driver.findElements(By.cssSelector("li[class='gf-li'] a"));
		SoftAssert a = new SoftAssert();//Soft clase assert object
		
		
		for(int i =0; i<links.size();i++)
		{

			String url=links.get(i).getAttribute("href");
			String Url2=links.get(i).getText();
			HttpURLConnection conn = (HttpURLConnection)new URI(url).toURL().openConnection();
			conn.setRequestMethod("HEAD");
			conn.connect();
			int respCode= conn.getResponseCode();
			System.out.println(respCode);
			a.assertTrue(respCode<400, "the failed link: "+Url2+" and Code " +respCode);
			
			
//			if (respCode>400)
//			{
//				System.out.println("the failed link: "+Url2+" and Code " +respCode);
//				Assert.assertTrue(false);
//				
//			}
			
			
		}
		
		a.assertAll();
		
//		String url=driver.findElement(By.cssSelector("a[href*='brokenlink']")).getAttribute("href");
//		HttpURLConnection conn = (HttpURLConnection)new URI(url).toURL().openConnection();
//		conn.setRequestMethod("HEAD");
//		conn.connect();
//		int respCode= conn.getResponseCode();
//		System.out.println(respCode);    //lecture 111
//		
	}

	


	}


