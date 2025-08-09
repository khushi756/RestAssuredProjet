package StepDefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import POM.SignUpPOM;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SignupPage {
	
	  public WebDriver driver;
	  
	  public SignUpPOM sp;
	  
		@Given("Launch the Chrome Browser")
		public void launch_the_chrome_browser() {
		    driver=new ChromeDriver();
		    driver.manage().window().maximize();
		   sp=new SignUpPOM(driver);
		}

		@Given("User will go on Signup Page")
		public void user_will_go_on_signup_page() {
			 driver.get("https://www.montecarlo.in/");
		}

		@When("User click on Signup button")
		public void user_click_on_signup_button() {
			sp.login();
			sp.signup();
			
		}

		@Then("user enters first name")
		public void user_enters_first_name() {
		sp.firstname("Pooja");
		}

		@Then("user enters last name")
		public void user_enters_last_name() {
		    sp.lastname("lastname");
		}

		@Then("user enters date")
		public void user_enters_date() {
		    sp.dateOfBirth("09-08-2004");
		}

		@Then("user enters email")
		public void user_enters_email() {
		   sp.email("anarasepooja0@gmail.com");
		}

		@Then("user enters mobile")
		public void user_enters_mobile() {
		   sp.mobile("9894894750");
		}

		@Then("user enters gender")
		public void user_enters_gender() {
			sp.gender("Male");
		   
		    
		}

		@Then("user enters password")
		public void user_enters_password() {
		    sp.password("Pooja@123");
		}

		@Then("click on Create Account button")
		public void click_on_create_account_button() {
		   sp.account();
		}


}
