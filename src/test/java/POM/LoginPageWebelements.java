package POM;

import org.frameWork.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPageWebelements extends BaseClass
{

  public LoginPageWebelements() {
	  
	  PageFactory.initElements(driver, this);
	  
  }
  
  @FindBy(id = "username")
  private WebElement Loginusername;
  
  @FindBy(id = "password")
  private WebElement Loginpassword;
  
  @FindBy(id = "login")
  private WebElement loginbtn;
  

  @FindBy(id = "location")
  private WebElement Location;
  
  

public WebElement getLoginusername() {
	return Loginusername;
}


public WebElement getLoginpassword() {
	return Loginpassword;
}


public WebElement getLoginbtn() {
	return loginbtn;
}

public void selectLocation() {
	return ;
}

}
