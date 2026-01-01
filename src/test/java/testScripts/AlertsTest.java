package testScripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import pageObjects.Alerts;
import testBase.baseClass;

public class AlertsTest extends baseClass
{
    
	
	@Test(groups={"Regression"})
	public void testAlerts() 
	{
		Alerts ap = new Alerts(driver);
		ap.alertsHandling();
	}	

}
