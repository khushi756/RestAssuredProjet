package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WomenPOM {
	
	@FindBy(xpath="//*[@id=\"shopify-section-sections--24442057392416__header\"]/store-header/div/div/nav/desktop-navigation/ul/li[2]/a")
	private WebElement women;
	
	@FindBy(xpath="//*[@id=\"desktop-menu-2\"]/div/div/div[1]/div[2]/div/ul/li[4]/a")
	private WebElement kurtisset;
	
	@FindBy(xpath="//*[@id=\"facet-filters-form\"]/div/div[3]/button/div[1]")
	private WebElement plusicon;
	
	
	@FindBy(xpath="//*[@id=\"facet-main\"]/product-list/div/product-item[1]/div[1]/a[1]")
	private WebElement wishlist;

	public WebDriver driver;
	
	public WomenPOM (WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void women() {
		Actions a=new Actions(driver);
		a.moveToElement(women).perform();
	}
	public void kurti() {
		kurtisset.click();
	}
	public void plus() {
		plusicon.click();
	}
	
	
	public void wishlist() {
		wishlist.click();
	}

}
