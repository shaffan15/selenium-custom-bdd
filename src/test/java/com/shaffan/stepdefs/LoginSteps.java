package com.shaffan.stepdefs;


import org.testng.Assert;

import com.shaffan.pages.LoginPage;
import com.shaffan.utils.ConfigReader;
import com.shaffan.utils.DriverFactory;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {

	LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
	
	@Given("I am on the OrangeHRM login page")
    public void i_am_on_the_login_page() {
        String url = ConfigReader.getProperty("url");
        DriverFactory.getDriver().get(url);
    }

    @When("I enter username {string} and password {string}")
    public void i_enter_credentials(String username, String password) {
        // Passing the data from the feature file ("Admin", "admin123")
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }

    @And("I click on the login button")
    public void i_click_login() {
        loginPage.clickSubmit();
    }
    
    @Then("I should be redirected to the dashboard")
    public void i_verify_dashboard() {
        // Simple assertion reusing driver
        String title = DriverFactory.getDriver().getTitle();
        Assert.assertTrue (title.contains("OrangeHRM"));
    }
	
}
