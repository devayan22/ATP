package pageObjects;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import testBase.baseClass;

public class Alerts extends basePage {

	
	@FindBy(xpath="//button[text()='Simple Alert']")
	private WebElement simpleAlertButton;
	
	@FindBy(xpath="//button[text()='Confirmation Alert']")
	private WebElement confirmationAlertButton;
	
	@FindBy(xpath="//button[text()='Prompt Alert']")
	private WebElement promptAlertButton ;
	
	/*
	public Alerts(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	*/
	public Alerts(WebDriver driver) {
		super(driver);
	}
	
	
	public void alertsHandling() {
		
		simpleAlertButton.click();
		Alert al = driver.switchTo().alert();
		al.accept();
		confirmationAlertButton.click();
		al.dismiss();
		promptAlertButton.click();
		al.accept();
	}

}
