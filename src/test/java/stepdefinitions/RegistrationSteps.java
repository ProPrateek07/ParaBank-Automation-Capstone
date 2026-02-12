package stepdefinitions;

import base.DriverManager;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.LoginPage;
import pages.RegistrationPage;

import java.util.List;
import java.util.Map;

/**
 * Step definitions for Registration feature
 */
public class RegistrationSteps {
    
    private LoginPage loginPage;
    private RegistrationPage registrationPage;
    private String generatedUsername;
    
    @When("I click on Register link")
    public void i_click_on_register_link() {
        loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.clickRegisterLink();
        registrationPage = new RegistrationPage(DriverManager.getDriver());
    }
    
    @Then("I should be on registration page")
    public void i_should_be_on_registration_page() {
        String pageHeader = registrationPage.getPageHeader();
        Assert.assertTrue(pageHeader.contains("Signing up is easy"), 
            "Registration page is not displayed");
    }
    
    @When("I fill registration form with valid details")
    public void i_fill_registration_form_with_valid_details(DataTable dataTable) {
        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);
        Map<String, String> userData = data.get(0);
        
        registrationPage.fillRegistrationForm(
            userData.get("FirstName"),
            userData.get("LastName"),
            userData.get("Address"),
            userData.get("City"),
            userData.get("State"),
            userData.get("ZipCode"),
            userData.get("Phone"),
            userData.get("SSN"),
            "", // Username - to be filled later
            "", // Password - to be filled later
            ""  // Confirm Password - to be filled later
        );
    }
    
    @When("I enter new username and password")
    public void i_enter_new_username_and_password() {
        // Generate unique username with timestamp
        generatedUsername = "user" + System.currentTimeMillis();
        String password = "Test@123";
        
        registrationPage = new RegistrationPage(DriverManager.getDriver());
        registrationPage.fillRegistrationForm(
            "", "", "", "", "", "", "", "", 
            generatedUsername, password, password
        );
    }
    
    @When("I click on Register button")
    public void i_click_on_register_button() {
        registrationPage.clickRegister();
    }
    
    @Then("I should see registration success message")
    public void i_should_see_registration_success_message() {
        Assert.assertTrue(registrationPage.isSuccessMessageDisplayed(), 
            "Registration success message is not displayed");
    }
    
    @When("I leave mandatory fields blank")
    public void i_leave_mandatory_fields_blank() {
        registrationPage = new RegistrationPage(DriverManager.getDriver());
        // Don't fill any fields - leave them blank
    }
    
    @Then("I should see validation errors")
    public void i_should_see_validation_errors() {
        Assert.assertTrue(registrationPage.isErrorMessageDisplayed(), 
            "Validation errors are not displayed");
    }
    
    @Then("I should see registration form fields")
    public void i_should_see_registration_form_fields() {
        String pageHeader = registrationPage.getPageHeader();
        Assert.assertTrue(pageHeader.contains("Signing up"), 
            "Registration form is not displayed");
    }
}
