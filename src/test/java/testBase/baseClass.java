package testBase;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import pageObjects.basePage;

public class baseClass  
{

	protected WebDriver driver;
	
	@BeforeClass(groups= {"Sanity","Regression"})
	//@BeforeClass
	@Parameters({"os","browser"})
	public void setup(String os, String br) {
		
		switch(br.toLowerCase()) 
		{
		case "chrome" : driver = new ChromeDriver(); break;
		case "edge" : driver=new EdgeDriver(); break;
		case "firefox" : driver=new FirefoxDriver(); break;
		default :System.out.println("No suitable driver found");return;
		}
		
		driver.manage().deleteAllCookies();
		driver.manage().timeouts(). implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
	}
	
	@AfterClass(groups={"Sanity","Regression"})
	//@AfterClass
	public void tearDown() {
		driver.quit();
	}	
}
