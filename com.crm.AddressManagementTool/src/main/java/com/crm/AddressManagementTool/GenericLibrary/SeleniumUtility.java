package com.crm.AddressManagementTool.GenericLibrary;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
/**@author Anusha NS
 * This Class is a generic class used to get basic methods to reuse in the base class
 */

public class SeleniumUtility
{
	/**
	 * It has a method to launch the browser
	 * @param driver
	 */
	public void MaximizingBrowser(WebDriver driver)
	{
		driver.manage().window().maximize();
	}
	/**
	 * It has a method to impilictly wait
	 * @param driver
	 */
	public void ImplicitWait(WebDriver driver)
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	/**
	 * it has a method to navigate to application
	 * @param driver
	 * @param url
	 */
	public void navigateToAddressManagementTool(WebDriver driver , String url)
	{
		driver.get(url);
	}
	/**
	 * It has method where we have actions class for mouse actions like mouse hover
	 * @param driver
	 * @param address
	 */
	public void mouseHover(WebDriver driver, WebElement address )
	{
		Actions a = new Actions(driver);
		a.moveToElement(address).perform();
	}
	/**
	 * this is a generic method used to handle dropdown using contains visible textusing slect method
	 * @param element
	 * @param text
	 */
	public void handlDropdownByContainsVisibleText(WebElement element,String text)
	{
		Select s = new Select(element);
		s.selectByContainsVisibleText(text);
	}
	/**
	 * this is a generic method which is used to select option from the dorpdown by using value.
	 * @param element
	 * @param text
	 */
	public void handlDropdownByValueText(WebElement element,String text)
	{
		Select s = new Select(element);
		s.selectByVisibleText(text);
	}
	
	public void closeBrowser(WebDriver driver)
	{
		driver.quit();
	}
}
