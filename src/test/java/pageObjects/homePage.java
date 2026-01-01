package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import testBase.baseClass;

public class homePage extends basePage {
	
	
	@FindBy(xpath="//*[@id=\"name\"]")
	private WebElement name;
	
	@FindBy(xpath="//*[@id=\"email\"]")
	private WebElement email;
	
	@FindBy(xpath="//*[@id=\"phone\"]")
	private WebElement phone;

	/*
	public homePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	*/
	public homePage(WebDriver driver) {
		super(driver);
	}
	
	public void fillDetails() {
		
		name.click();
		name.sendKeys("Dev");
		email.click();
		email.sendKeys("abc@gmail.com");
		phone.click();
		phone.sendKeys("123456");
		
	}
	
}
