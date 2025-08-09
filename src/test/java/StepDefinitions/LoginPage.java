package StepDefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import POM.LoginPOM;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginPage {
	public WebDriver driver;
	public LoginPOM lp;
	
	@Given("Launch the Browser")
	public void launch_the_browser() {
	    driver=new ChromeDriver();
	    driver.manage().window().maximize();
	    lp=new LoginPOM(driver);
	    
	}

	@Given("User will go on login\\/signup Page")
	public void user_will_go_on_login_signup_page() {
		driver.get("https://www.montecarlo.in/");
	    
	}

	@When("User click on login button")
	public void user_click_on_login_button() {
		lp.login1();
	   lp.loginButton();
	}

	@Then("user enters emailID")
	public void user_enters_email_id() {
	    lp.email("anarasepooja7@gmail.com");
	}

	@Then("user enters Password")
	public void user_enters_password() {
	    lp.password("Pooja@123");
	}

	@Then("click on Login button")
	public void click_on_login_button() {
	    lp.login();
	}

}
