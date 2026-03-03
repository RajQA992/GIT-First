package Introductioncodestepbystep;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class lecture94 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		System.out.println(driver.findElements(By.tagName("a")).size());
		
		
		WebElement footerdriver = driver.findElement(By.id("gf-BIG"));   //lecture 94 and 95 and limited to footer section
		System.out.println(footerdriver.findElements(By.tagName("a")).size());   
		
		WebElement column1driver=footerdriver.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
		System.out.println(column1driver.findElements(By.tagName("a")).size());   //lecture 94 and 95
		int columnlinksize= column1driver.findElements(By.tagName("a")).size();
		//click on each link of column 1 and check if page are open
		
		for (int i=1;i<columnlinksize;i++)
		{
			String clickonlink = Keys.chord(Keys.CONTROL,Keys.ENTER);
			
			column1driver.findElements(By.tagName("a")).get(i).sendKeys(clickonlink);   //lecture 96
			Thread.sleep(5000);
		}  //open all the tabs
		
			Set <String> abc = driver.getWindowHandles();
			Iterator<String> it= abc.iterator();
			while(it.hasNext())
			{
				driver.switchTo().window(it.next());
				System.out.println(driver.getTitle());    //get title of all pages   lecture 97
			}
		}
		
		
		
	}


