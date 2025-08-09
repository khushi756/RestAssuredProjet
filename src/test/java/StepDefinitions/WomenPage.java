package StepDefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import POM.WomenPOM;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class WomenPage {
	public WebDriver driver;
	public WomenPOM ap;
	

	@Given("Launch the Browser that we launch")
	public void launch_the_browser_that_we_launch() {
		driver=new ChromeDriver();
	    driver.manage().window().maximize();
	    ap=new WomenPOM(driver);
	}

	@Given("User will go on home Page")
	public void user_will_go_on_home_page() {
		driver.get("https://www.montecarlo.in/");
	}

	@When("User mouseover on Women")
	public void user_mouseover_on_women() {
	   ap.women();
	}

	@When("click on Kurtis Set")
	public void click_on_kurtis_set() {
	    ap.kurti();
	}

	@When("user click on color plus icon")
	public void user_click_on_color_plus_icon() {
	   ap.plus();
	}

	

	@Then("user click on red heart and add to wishlist")
	public void user_click_on_red_heart_and_add_to_wishlist() {
	    ap.wishlist();
	}
}
