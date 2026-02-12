package stepdefinitions;

import base.ConfigLoader;
import base.DriverManager;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.AccountsOverviewPage;
import pages.LoginPage;

import java.util.List;
import java.util.Map;

/**
 * Step definitions for Login feature
 */
public class LoginSteps {
    
    private LoginPage loginPage;
    private AccountsOverviewPage accountsPage;
    private ConfigLoader config = ConfigLoader.getInstance();
    
    @Given("I navigate to ParaBank application")
    public void i_navigate_to_parabank_application() {
        DriverManager.navigateToApp();
        loginPage = new LoginPage(DriverManager.getDriver());
    }
    
    @When("I enter valid username and password")
    public void i_enter_valid_username_and_password() {
        loginPage.enterUsername(config.getValidUsername());
        loginPage.enterPassword(config.getValidPassword());
    }
    
    @When("I enter username {string} and password {string}")
    public void i_enter_username_and_password(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }
    
    @When("I leave username and password blank")
    public void i_leave_username_and_password_blank() {
        loginPage.enterUsername("");
        loginPage.enterPassword("");
    }
    
    @When("I click on Login button")
    public void i_click_on_login_button() {
        loginPage.clickLoginButton();
    }
    
    @Then("I should be logged in successfully")
    public void i_should_be_logged_in_successfully() {
        accountsPage = new AccountsOverviewPage(DriverManager.getDriver());
        Assert.assertTrue(accountsPage.isUserLoggedIn(), 
            "User is not logged in successfully");
    }
    
    @Then("I should see Accounts Overview page")
    public void i_should_see_accounts_overview_page() {
        accountsPage = new AccountsOverviewPage(DriverManager.getDriver());
        String title = accountsPage.getAccountsPageTitle();
        Assert.assertTrue(title.contains("Accounts Overview"), 
            "Accounts Overview page is not displayed");
    }
    
    @Then("I should see error message")
    public void i_should_see_error_message() {
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
            "Error message is not displayed");
    }
    
    @Then("I should see error message containing {string}")
    public void i_should_see_error_message_containing(String expectedText) {
        String errorMessage = loginPage.getErrorMessage();
        Assert.assertTrue(errorMessage.toLowerCase().contains(expectedText.toLowerCase()), 
            "Error message does not contain expected text: " + expectedText);
    }
    
    @Then("I should remain on login page")
    public void i_should_remain_on_login_page() {
        Assert.assertTrue(loginPage.isLoginButtonDisplayed(), 
            "User is not on login page");
    }
    
    @Then("I should see username field")
    public void i_should_see_username_field() {
        Assert.assertTrue(loginPage.isUsernameFieldDisplayed(), 
            "Username field is not displayed");
    }
    
    @Then("I should see password field")
    public void i_should_see_password_field() {
        Assert.assertTrue(loginPage.isPasswordFieldDisplayed(), 
            "Password field is not displayed");
    }
    
    @Then("I should see login button")
    public void i_should_see_login_button() {
        Assert.assertTrue(loginPage.isLoginButtonDisplayed(), 
            "Login button is not displayed");
    }
    
    @Then("I should see register link")
    public void i_should_see_register_link() {
        Assert.assertTrue(loginPage.isRegisterLinkDisplayed(), 
            "Register link is not displayed");
    }
    
    @Then("I should see forgot login link")
    public void i_should_see_forgot_login_link() {
        Assert.assertTrue(loginPage.isForgotLoginLinkDisplayed(), 
            "Forgot login link is not displayed");
    }
    
    @Given("I login with valid credentials")
    public void i_login_with_valid_credentials() {
        loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.login(config.getValidUsername(), config.getValidPassword());
    }
}
