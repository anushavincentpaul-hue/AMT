package ObjectRepos;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationPage 
{
	 
	@FindBy(xpath="//img[@title='Create Organization...']")private WebElement PlusIcone;
	
	@FindBy(name ="accountname")private WebElement orgName;
	
	@FindBy(xpath="//td[text()='Email ']/following-sibling::td/child::input[@class='detailedViewTextBox']")
	private WebElement EmailTxtbox;
	
	@FindBy(name="industry")private WebElement IndustryType;
	
	@FindBy(name="accounttype")private WebElement TypeOfAccountDropDown;
	
	@FindBy(name="bill_street")private WebElement BillingStreet;
	
	@FindBy(name="ship_street")private WebElement ShippingStreet;

	@FindBy(name="bill_city")private WebElement BillingCity;
	
	@FindBy(name="ship_city")private WebElement ShippingCity;
	
	@FindBy(name="bill_state")private WebElement BillingState;
	
	@FindBy(name="ship_state")private WebElement ShippingState;
	
	@FindBy(name="button")private WebElement saveButton;
	
	/**
	 * @return the saveButton
	 */
	public WebElement getSaveButton() {
		return saveButton;
	}


	/**
	 * @return the billingCity
	 */
	public WebElement getBillingCity() {
		return BillingCity;
	}


	/**
	 * @return the shippingCity
	 */
	public WebElement getShippingCity() {
		return ShippingCity;
	}


	/**
	 * @return the billingState
	 */
	public WebElement getBillingState() {
		return BillingState;
	}


	/**
	 * @return the shippingState
	 */
	public WebElement getShippingState() {
		return ShippingState;
	}


	@FindBy(id="bill_country")private WebElement Billingcountry;
	
	@FindBy(id="ship_country")private WebElement ShippingCountry;
	
	@FindBy(name="description")private WebElement Description;
	
	@FindBy(name="button")private WebElement Button;

	
public OrganizationPage(WebDriver driver) 
{
	PageFactory.initElements(driver,this);
}


/**
 * @return the plusIcone
 */
public WebElement getPlusIcone() {
	return PlusIcone;
}


/**
 * @return the orgName
 */
public WebElement getOrgName() {
	return orgName;
}


/**
 * @return the emailTxtbox
 */
public WebElement getEmailTxtbox() {
	return EmailTxtbox;
}


/**
 * @return the industryType
 */
public WebElement getIndustryType() {
	return IndustryType;
}


/**
 * @return the typeOfAccountDropDown
 */
public WebElement getTypeOfAccountDropDown() {
	return TypeOfAccountDropDown;
}


/**
 * @return the billingStreet
 */
public WebElement getBillingStreet() {
	return BillingStreet;
}


/**
 * @return the shippingStreet
 */
public WebElement getShippingStreet() {
	return ShippingStreet;
}


/**
 * @return the billingcountry
 */
public WebElement getBillingcountry() {
	return Billingcountry;
}


/**
 * @return the shippingCountry
 */
public WebElement getShippingCountry() {
	return ShippingCountry;
}


/**
 * @return the description
 */
public WebElement getDescription() {
	return Description;
}


/**
 * @return the button
 */
public WebElement getButton() {
	return Button;
}


}