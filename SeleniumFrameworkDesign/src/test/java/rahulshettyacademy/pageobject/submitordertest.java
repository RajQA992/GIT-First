package test.java.rahulshettyacademy.pageobject;

import java.time.Duration;
import java.util.List;
import org.testng.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class submitordertest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	//	WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));
		
		//driver.get("https://rahulshettyacademy.com/client");
		Landingpagejava landingpage= new Landingpagejava(driver);
		landingpage.GoTo();
//		driver.findElement(By.id("userEmail")).sendKeys("Raj1@gmail.com");
//		driver.findElement(By.id("userPassword")).sendKeys("Rajender@1");
//		driver.findElement(By.cssSelector(".btn.btn")).click();
		landingpage.loginApplication("Raj1@gmail.com", "Rajender@1");
		
		String coat = "ZARA COAT 3";
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		
		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		WebElement prod= products.stream().filter(product->
		product.findElement(By.cssSelector("b")).getText().equals(coat)).findFirst().orElse(null);
		
		prod.findElement(By.cssSelector(".btn.w-10")).click();
		
	
	String text = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container"))).getText();
	System.out.println(text);
	
	
	// Wait until loading spinner disappears
	wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));
	
	driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
	
	
	List<WebElement> cartproduct = driver.findElements(By.cssSelector(".cartSection h3"));
	
	boolean match = cartproduct.stream().anyMatch(prodname->prodname.getText().equalsIgnoreCase(coat));
	Assert.assertTrue(match);
	driver.findElement(By.xpath("//button[text()='Checkout']")).click();
	
	// Wait for dropdown options to appear
	driver.findElement(By.cssSelector("input[placeholder='Select Country']")).sendKeys("Ind");
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
	
	List <WebElement> countryname = driver.findElements(By.cssSelector(".ta-item"));
	countryname.stream().filter(cn->cn.getText().equalsIgnoreCase("India")).findFirst()
	        .ifPresent(WebElement::click);
	
	driver.findElement(By.cssSelector(".btnn.action__submit.ng-star-inserted")).click();
	
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("label[class='ng-star-inserted']")));
	System.out.println(driver.findElement(By.cssSelector("label[class='ng-star-inserted']")).getText());
	
	
	//till lecture 157
	
	
	
	
	
	
	}

}
