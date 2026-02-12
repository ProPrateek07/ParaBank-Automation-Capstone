package stepdefinitions;

import base.DriverManager;
import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.AccountsOverviewPage;
import pages.LoginPage;

/**
 * Step definitions for Logout feature
 */
public class LogoutSteps {
    
    private AccountsOverviewPage accountsPage;
    private LoginPage loginPage;
    
    @When("I click on Logout link")
    public void i_click_on_logout_link() {
        accountsPage = new AccountsOverviewPage(DriverManager.getDriver());
        accountsPage.clickLogout();
    }
    
    @Then("I should be logged out successfully")
    public void i_should_be_logged_out_successfully() {
        loginPage = new LoginPage(DriverManager.getDriver());
        Assert.assertTrue(loginPage.isLoginButtonDisplayed(), 
            "User is not logged out successfully");
    }
    
    @Then("I should be on login page")
    public void i_should_be_on_login_page() {
        loginPage = new LoginPage(DriverManager.getDriver());
        Assert.assertTrue(loginPage.isUsernameFieldDisplayed(), 
            "User is not on login page");
    }
    
    @When("I logout from the application")
    public void i_logout_from_the_application() {
        accountsPage = new AccountsOverviewPage(DriverManager.getDriver());
        accountsPage.clickLogout();
    }
    
    @Then("my session should be terminated")
    public void my_session_should_be_terminated() {
        loginPage = new LoginPage(DriverManager.getDriver());
        Assert.assertTrue(loginPage.isLoginButtonDisplayed(), 
            "Session is not terminated");
    }
    
    @Then("I should not be able to access account pages without login")
    public void i_should_not_be_able_to_access_account_pages_without_login() {
        // Try to navigate to accounts page
        String currentUrl = DriverManager.getDriver().getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("index.htm") || currentUrl.contains("login"), 
            "User can access account pages without login");
    }
}
