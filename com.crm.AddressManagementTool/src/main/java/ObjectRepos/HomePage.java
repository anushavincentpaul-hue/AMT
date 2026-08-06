package ObjectRepos;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.AddressManagementTool.GenericLibrary.SeleniumUtility;

public class HomePage 
{
	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")private WebElement admin;
	
	@FindBy(xpath="//a[text()='Sign Out']")private WebElement signout;
	
	@FindBy(xpath="//img[@src=themes/softed/images/Home.PNG]")private WebElement HomePage;
	
	@FindBy(xpath="//a[text()='Organizations']/parent::td[@class='tabUnSelected']")private WebElement OrgMadule;
	
	public  HomePage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}

	/**
	 * @return the homePage
	 */
	public WebElement getHomePage() {
		return HomePage;
	}

	/**
	 * @return the orgMadule
	 */
	public WebElement getOrgMadule() {
		return OrgMadule;
	}

	public WebElement getAdmin() {
		return admin;
	}

	public WebElement getSignout() {
		return signout;
	}
	
	public void logOutFromAddressManagementTool(WebDriver driver)
	{
		SeleniumUtility sutil1 = new SeleniumUtility();
		HomePage lo = new HomePage(driver);
		WebElement element = lo.getAdmin();
		sutil1.mouseHover(driver, element);
		lo.getSignout().click();
	}
}
