package Interfaces;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

	
	public class LoginSteps {

	    WebDriver driver;
	    LoginPage loginPage;

	    @Given("I am on the login page")
	    public void i_am_on_the_login_page() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://example.com/login");
	        loginPage = new LoginPage(driver);
	    }

	    @When("I enter username {string} and password {string}")
	    public void i_enter_credentials(String username, String password) {
	        loginPage.enterUsername(username);
	        loginPage.enterPassword(password);
	    }

	    @And("I click the login button")
	    public void i_click_the_login_button() {
	        loginPage.clickLogin();
	    }

	    @Then("I should see the dashboard")
	    public void i_should_see_the_dashboard() {
	        loginPage.verifyDashboardVisible();
	        driver.quit();
	    }
	


}
