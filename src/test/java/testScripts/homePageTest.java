package testScripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pageObjects.Alerts;
import pageObjects.homePage;
import testBase.baseClass;


public class homePageTest extends baseClass {
	
    @Test(groups={"Sanity"})
	public void Testhomepage() 
	{
		homePage hp = new homePage(driver);
		hp.fillDetails();
	}

}
