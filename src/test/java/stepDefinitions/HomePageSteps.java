package stepDefinitions;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import factory.BaseClass;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pageObjects.HomePage;

public class HomePageSteps {
	
	WebDriver driver;
	HomePage hp;
	
	@Given("URL loads succesfully")
	public void url_loads_succesfully() {
		BaseClass.getLogger().info("initialize Browzer and URL");
	}

	@When("application logo should be displayed")
	public void application_logo_should_be_displayed() {
		hp =new HomePage(BaseClass.getDriver());
		Boolean targetpage =hp.myAccountPresent();
				Assert.assertEquals(targetpage, true);
		BaseClass.getLogger().info("AppLogo verified");
	    
	}

	@And("get title of the page")
	public void get_title_of_the_page() {
		
		
		String title=BaseClass.getDriver().getTitle();
		BaseClass.getLogger().info("Title of the page is:"+ title);
		System.out.println(title);
		
	    
	}



}
