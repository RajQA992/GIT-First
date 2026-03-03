package test.java.rahulshettyacademy.pageobject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import test.java.rahulshettyacademy.AbstractComponents.AbstractComponenents;

public class Productcatalog extends AbstractComponenents {

WebDriver driver;
public Productcatalog(WebDriver driver)
{
	super(driver);
	this.driver = driver;
	PageFactory.initElements(driver, this);
	
}

//List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
@FindBy(css=".mb-3")
List<WebElement> products;

@FindBy(css=".ng-animating")
WebElement spinner;



By productsBy= By.cssSelector(".mb-3");
By addToCart = By.cssSelector(".btn.w-10");
By toastMessage =By.cssSelector("#toast-container");
public List<WebElement> getProductList()
{
	waitForElementToAppear(productsBy);
	return products;
}

public WebElement getProductByName(String coat)
{
	WebElement prod= getProductList().stream().filter(product->
	product.findElement(By.cssSelector("b")).getText().equals(coat)).findFirst().orElse(null);
	return prod;
}
public void addProductToCart(String coat ) 
{
	WebElement prod= getProductByName(coat);
	prod.findElement(addToCart).click();
	waitForElementToAppear(toastMessage);
	waitForElementToDisappear(spinner);
	
}
}
