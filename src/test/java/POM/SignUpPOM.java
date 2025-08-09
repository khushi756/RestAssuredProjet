package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;


public class SignUpPOM {
	

	@FindBy(xpath="//span[contains(text(),'Login/Signup')]")
	private WebElement login;
	
	@FindBy(xpath="//a[text()='Sign Up']")
	private WebElement signup;
	
	@FindBy(id="customer[first_name]")
	private WebElement firstname;
	
	@FindBy(id="customer[last_name]")
	private WebElement lastname;
	
	@FindBy(id="dob")
	private WebElement dob;
	
	@FindBy(id="customer[email]")
	private WebElement email;
	
	@FindBy(id="phone")
	private WebElement phone;
	
	@FindBy(id="gender")
	private WebElement gender;
	
	@FindBy(id="customer[password]")
	private WebElement password;
	
	@FindBy(xpath="//span[text()='Create account']")
	private WebElement account;
	
	public SignUpPOM (WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void login() {
		login.click();
	}
	
	public void signup() {
		signup.click();
	}
	
	public void firstname(String name) {
		firstname.sendKeys(name);
	}
	public void lastname(String name) {
		lastname.sendKeys(name);
	}
	
	public void dateOfBirth(String dob1) {
		dob.sendKeys(dob1);
	}
	
	public void email(String email1) {
		email.sendKeys(email1);
	}
	
	public void mobile(String phone1) {
		phone.sendKeys(phone1);
	}
	
	public WebElement gender(String gender1) {
	    Select s=new Select(gender);
	    s.selectByVisibleText(gender1);
		return gender;
	}
	
	public void password(String pass) {
		password.sendKeys(pass);
	}
	
	public void account() {
		account.click();
	}
	

}
