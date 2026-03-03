package test.java.rahulshettyacademy.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import test.java.rahulshettyacademy.AbstractComponents.AbstractComponenents;

public class Landingpagejava extends AbstractComponenents {

	WebDriver driver;

	public  Landingpagejava(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		

	}

	@FindBy(id = "userEmail")
	WebElement useremail;

	@FindBy(id = "userPassword")
	WebElement passwordE;

	@FindBy(css = ".btn.btn")
	WebElement submit;

	public Productcatalog loginApplication(String email, String password) {
		useremail.sendKeys(email);
		passwordE.sendKeys(password);
		submit.click();
		Productcatalog ProductCatalogue = new Productcatalog(driver);
		return ProductCatalogue;


	}

	public void GoTo() {
		driver.get("https://rahulshettyacademy.com/client");
	}
}
