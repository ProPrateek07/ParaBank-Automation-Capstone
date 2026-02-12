package stepdefinitions;

import base.DriverManager;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.AccountsOverviewPage;
import pages.UpdateContactInfoPage;

import java.util.List;
import java.util.Map;

/**
 * Step definitions for Update Contact Info feature
 */
public class UpdateContactInfoSteps {
    
    private AccountsOverviewPage accountsPage;
    private UpdateContactInfoPage updateContactPage;
    
    @When("I click on Update Contact Info link")
    public void i_click_on_update_contact_info_link() {
        accountsPage = new AccountsOverviewPage(DriverManager.getDriver());
        accountsPage.clickUpdateContactInfo();
        updateContactPage = new UpdateContactInfoPage(DriverManager.getDriver());
    }
    
    @Then("I should be on Update Contact Info page")
    public void i_should_be_on_update_contact_info_page() {
        String pageTitle = updateContactPage.getPageTitle();
        Assert.assertTrue(pageTitle.contains("Update Profile"), 
            "Update Contact Info page is not displayed");
    }
    
    @When("I update contact information with valid details")
    public void i_update_contact_information_with_valid_details(DataTable dataTable) {
        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);
        Map<String, String> contactData = data.get(0);
        
        updateContactPage.updateContactInfo(
            contactData.get("FirstName"),
            contactData.get("LastName"),
            contactData.get("Address"),
            contactData.get("City"),
            contactData.get("State"),
            contactData.get("ZipCode"),
            contactData.get("Phone")
        );
    }
    
    @When("I click on Update Profile button")
    public void i_click_on_update_profile_button() {
        updateContactPage.clickUpdateProfile();
    }
    
    @Then("I should see profile updated message")
    public void i_should_see_profile_updated_message() {
        Assert.assertTrue(updateContactPage.isProfileUpdated(), 
            "Profile updated message is not displayed");
    }
    
    @When("I update contact information with invalid data")
    public void i_update_contact_information_with_invalid_data() {
        updateContactPage.updateContactInfo("", "", "", "", "", "", "");
    }
    
    @Then("I should see validation errors for contact info")
    public void i_should_see_validation_errors_for_contact_info() {
        Assert.assertTrue(updateContactPage.isErrorMessageDisplayed(), 
            "Validation errors are not displayed");
    }
    
    @When("I update my contact information")
    public void i_update_my_contact_information() {
        updateContactPage.updateContactInfo(
            "Updated", "Name", "Updated Address", 
            "Updated City", "CA", "99999", "9999999999"
        );
        updateContactPage.clickUpdateProfile();
    }
    
    @Then("my contact details should be updated successfully")
    public void my_contact_details_should_be_updated_successfully() {
        String successMessage = updateContactPage.getSuccessMessage();
        Assert.assertFalse(successMessage.isEmpty(), 
            "Contact details were not updated successfully");
    }
    
    @Then("I should be able to see new contact information")
    public void i_should_be_able_to_see_new_contact_information() {
        Assert.assertTrue(updateContactPage.isProfileUpdated(), 
            "New contact information is not visible");
    }
}
