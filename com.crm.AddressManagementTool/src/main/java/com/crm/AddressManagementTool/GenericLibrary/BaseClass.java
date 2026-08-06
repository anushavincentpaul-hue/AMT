package com.crm.AddressManagementTool.GenericLibrary;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import ObjectRepos.HomePage;
import ObjectRepos.LoginPage;

public class BaseClass 
{
	
	public static ThreadLocal<WebDriver> tdriver = new ThreadLocal<>();
	public static WebDriver getDriver() 
	{
		return tdriver.get();
	}
	public FileUtilities f = new FileUtilities();
	public SeleniumUtility sutil = new SeleniumUtility();
	HomePage hp = new HomePage(getDriver());
	
	@BeforeSuite
	public void ConnectToTheDB()
	{
		Reporter.log("DB connected succesfully",true);
	}
	@Parameters("browser")
	@BeforeTest
	public void launchBrowser(@Optional("chrome")String Browser) throws IOException
	{
		if(Browser.equalsIgnoreCase("chrome"))
		{
			tdriver.set(new ChromeDriver());
		}
		else if(Browser.equals("edge"))
		{
			tdriver.set(new EdgeDriver());
		}
		else if(Browser.equals("Firefox"))
		{
			tdriver.set(new FirefoxDriver());
		}
		else
		{
			tdriver.set(new ChromeDriver());
		}
		sutil.MaximizingBrowser(getDriver());
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		sutil.ImplicitWait(getDriver());
		FileUtilities f = new FileUtilities();
		String URL = f.readDataFromproperty("url");
//		driver.get(URL);
		sutil.navigateToAddressManagementTool(getDriver(), URL);
		Reporter.log("Browser is launched succesfully");
	}
	@BeforeMethod
	public void LogintoAddressManagementTool() throws IOException
	{
//		String un = f.readDataFromproperty("username");
//		driver.findElement(By.name("user_name")).sendKeys(un);
//		String pw = f.readDataFromproperty("password");
//		driver.findElement(By.name("user_password")).sendKeys(pw);
//		driver.findElement(By.id("submitButton")).click();
//		Reporter.log("Logged in to the AddressManagementTool",true);
//		
		String un = f.readDataFromproperty("username");
		LoginPage lp=new LoginPage(getDriver());
//		lp.getUsernametxt().sendKeys(un);
		String pw = f.readDataFromproperty("password");
//		lp.getPwdtxt().sendKeys(pw);
//		lp.getLoginbtn().click();
		lp.LoginToAddressManagementTool(getDriver(), un, pw);
		Reporter.log("Logged in to the AddressManagementTool",true);
	}
	
	@AfterMethod
	public void LogoutfromAddressManagementTool()
	{
//		Actions a = new Actions(driver);
//		WebElement element = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
//		a.moveToElement(element).perform();
//		driver.findElement(By.xpath("//a[text()='Sign Out']")).click();
		
		hp.logOutFromAddressManagementTool(getDriver());
		Reporter.log("Logged out from the AddressManagementTool",true);
	}
	
	@AfterTest
	public void closeBrowser()
	{
		sutil.closeBrowser(getDriver());
	Reporter.log("Browser is launched succesfully");
	}
	
	@AfterMethod
	public void DisconnectToTheDB()
	{
		Reporter.log("DB Disconnected succesfully",true);
	}
	
}

