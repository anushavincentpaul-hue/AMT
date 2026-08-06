package ObjectRepos;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

//declaration
public class LoginPage 
{
	@FindBy(name="user_name") private WebElement usernametxt;
	@FindBy(name="user_password") private WebElement pwdtxt;
	@FindBy(id="submitButton") private WebElement Loginbtn;
	
	
//initialization
	


	public LoginPage(WebDriver driver) 
	{
		PageFactory.initElements(driver, this);
	}

	//utilization
	public WebElement getUsernametxt() {
		return usernametxt;
	}


	public WebElement getPwdtxt() {
		return pwdtxt;
	}


	public WebElement getLoginbtn() {
		return Loginbtn;
	}
	
	//bussiness Logic
	public void LoginToAddressManagementTool(WebDriver driver, String un, String pw )
	{
		LoginPage lp = new LoginPage(driver);
		lp.getUsernametxt().sendKeys(un);
		lp.getPwdtxt().sendKeys(pw);
		lp.getLoginbtn().click();
	}
	
	
}
