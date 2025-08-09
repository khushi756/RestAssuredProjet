package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPOM {

	@FindBy(xpath="//span[contains(text(),'Login/Signup')]")
	private WebElement login1;

	@FindBy(xpath="//a[text()='Log In'][1]")
	private WebElement loginButton;
	
	@FindBy(id="customer[email]")
	private WebElement email;
	
	@FindBy(id="customer[password]")
	private WebElement pass;
	
	@FindBy(xpath="//span[text()='Login']")
	private WebElement login;
	
	public LoginPOM(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void login1() {
		login1.click();
	}
	
	public void loginButton() {
		loginButton.click();
	}
	
	public void email(String email1) {
		email.sendKeys(email1);
	}
	
	public void password(String pass1) {
            pass.sendKeys(pass1);
	}
	
	public void login() {
		login.click();
	}
}
