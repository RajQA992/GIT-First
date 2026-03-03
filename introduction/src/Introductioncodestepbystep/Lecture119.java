package Introductioncodestepbystep;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Lecture119 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
	    driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
	    
	    driver.manage().window().maximize();
	    
	    //click on column

	    driver.findElement(By.xpath("//tr/th [1]")).click();
	    
	    //capture all webelement in list
	    
	  
	    List<WebElement> elementList =driver.findElements(By.xpath("//tr/td [1]"));
	    
	    
	    //grab capture all text in web elements in new list (original list)
	    
	    List<String> OriginalList= elementList.stream().map(s->s.getText()).collect(Collectors.toList());
	    //sort list and create this new list	
			
	    List<String> SortedList= OriginalList.stream().sorted().collect(Collectors.toList());
	    
	    
	    // compare both list original and sort list
	    Assert.assertTrue(OriginalList.equals(SortedList));
	    List <String> price;
	    //lecture 118 -scan the name column with get text>Beans>print the price of rice
	    do
	    {
	    	
	    	 List<WebElement> rows =driver.findElements(By.xpath("//tr/td [1]"));
	   price= rows.stream().filter(s->s.getText().contains("Rice")).map(s->getPriceVeggie(s)).collect(Collectors.toList());
	    price.forEach(a->System.out.println(a));
	    
	    if (price.size()<1)
	    {
	    	driver.findElement(By.cssSelector("a[aria-label='Next']")).click();
	    }
		} while (price.size()<1);
	    
	}

		private static String getPriceVeggie(WebElement s ) {
			// TODO Auto-generated method stub
			
		String priceValue = 	s.findElement(By.xpath("following-sibling::td[1]")).getText();
			return priceValue;
		
		
		
	}

}
