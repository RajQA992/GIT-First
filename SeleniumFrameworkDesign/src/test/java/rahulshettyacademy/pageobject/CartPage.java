package test.java.rahulshettyacademy.pageobject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import test.java.rahulshettyacademy.AbstractComponents.AbstractComponenents;

public class CartPage extends AbstractComponenents {

WebDriver driver;
public CartPage(WebDriver driver)
{
	super(driver);
	this.driver = driver;
	PageFactory.initElements(driver, this);
	
}

@FindBy(css=".totalRow button")
WebElement checkoutEle;


@FindBy(css=".cartSection h3")
private List<WebElement> productTitles;



public Boolean VerifyProductDispaly(String coat)
{
	Boolean match=productTitles.stream().anyMatch(prodname->prodname.getText().equalsIgnoreCase(coat));
			return match;
}
public void gotoCheckout()
{
	checkoutEle.click();
}

}
