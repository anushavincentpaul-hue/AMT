package com.crm.AddressManagementTool.Organization;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.AddressManagementTool.GenericLibrary.BaseClass;
import com.crm.AddressManagementTool.GenericLibrary.JavaUtility;
import com.crm.AddressManagementTool.GenericLibrary.ListenerImplimentation;

import ObjectRepos.HomePage;
import ObjectRepos.OrganizationPage;

@Listeners(ListenerImplimentation.class)

public class CreateOrganizationTest extends BaseClass
{
	@Test
	public void organization1() throws EncryptedDocumentException, IOException, InterruptedException
	{
		HomePage hp = new HomePage(getDriver());
		hp.getOrgMadule().click();
		OrganizationPage op = new OrganizationPage(getDriver());
		op.getPlusIcone().click();
		
		JavaUtility jutil = new JavaUtility();
		int rnum=jutil.getRandomeNumber();
		String name = f.readDataFromExcelFile("Organization",2 ,1);
		op.getOrgName().sendKeys(name+" "+rnum);
		
		String email=f.readDataFromExcelFile("Organization",2 ,2);
		op.getEmailTxtbox().sendKeys(email);
		
		String billingStreet=f.readDataFromExcelFile("Organization", 2, 3);
		op.getBillingStreet().sendKeys(billingStreet);
		String shippingStreet=f.readDataFromExcelFile("Organization", 2, 4);
		op.getShippingStreet().sendKeys(shippingStreet);
		
		String billingcity=f.readDataFromExcelFile("Organization", 2, 5);
		op.getBillingCity().sendKeys(billingcity);
		String shippingcity=f.readDataFromExcelFile("Organization", 2, 6);
		op.getShippingCity().sendKeys(shippingcity);
		
		String billingstate=f.readDataFromExcelFile("Organization", 2, 7);
		op.getBillingState().sendKeys(billingstate);
		String shippingstate=f.readDataFromExcelFile("Organization", 2, 8);
		op.getShippingState().sendKeys(shippingstate);
		
		String billingcountry=f.readDataFromExcelFile("Organization", 2, 9);
		op.getBillingcountry().sendKeys(billingcountry);
		
		String shippingcountry=f.readDataFromExcelFile("Organization", 2, 10);
		op.getShippingCountry().sendKeys(shippingcountry);
		
		
		WebElement	address=op.getIndustryType();
		sutil.handlDropdownByContainsVisibleText(address,"Technology");
		WebElement address1=op.getTypeOfAccountDropDown();
		sutil.handlDropdownByValueText(address1, "Partner");
		
		String description = f.readDataFromExcelFile("Organization", 2, 11);
		op.getDescription().sendKeys(description);
		
		op.getSaveButton().click();
		
		
		
		Thread.sleep(2000);
	}
	@Test(groups = "System")
	public void organization2() throws EncryptedDocumentException, IOException, InterruptedException
	{
		HomePage hp = new HomePage(getDriver());
		hp.getOrgMadule().click();
		OrganizationPage op = new OrganizationPage(getDriver());
		op.getPlusIcone().click();
		
		JavaUtility jutil = new JavaUtility();
		int rnum=jutil.getRandomeNumber();
		String name = f.readDataFromExcelFile("Organization",1 ,1);
		op.getOrgName().sendKeys(name+" "+rnum);
		
		String email=f.readDataFromExcelFile("Organization",1 ,2);
		op.getEmailTxtbox().sendKeys(email);
		
		String billingStreet=f.readDataFromExcelFile("Organization", 1, 3);
		op.getBillingStreet().sendKeys(billingStreet);
		String shippingStreet=f.readDataFromExcelFile("Organization", 1, 4);
		op.getShippingStreet().sendKeys(shippingStreet);
		
		String billingcity=f.readDataFromExcelFile("Organization", 1, 5);
		op.getBillingCity().sendKeys(billingcity);
		String shippingcity=f.readDataFromExcelFile("Organization", 1, 6);
		op.getShippingCity().sendKeys(shippingcity);
		
		String billingstate=f.readDataFromExcelFile("Organization", 1, 7);
		op.getBillingState().sendKeys(billingstate);
		String shippingstate=f.readDataFromExcelFile("Organization", 1, 8);
		op.getShippingState().sendKeys(shippingstate);
		
		String billingcountry=f.readDataFromExcelFile("Organization", 1, 9);
		op.getBillingcountry().sendKeys(billingcountry);
		
		String shippingcountry=f.readDataFromExcelFile("Organization", 1, 10);
		op.getShippingCountry().sendKeys(shippingcountry);
		
		
		WebElement	address=op.getIndustryType();
		sutil.handlDropdownByContainsVisibleText(address,"Education");
		WebElement address1=op.getTypeOfAccountDropDown();
		sutil.handlDropdownByValueText(address1, "Competitor");
		
		String description = f.readDataFromExcelFile("Organization", 1, 11);
		op.getDescription().sendKeys(description);
		
		op.getSaveButton().click();
		
		Thread.sleep(5000);
	}
	
	
}
