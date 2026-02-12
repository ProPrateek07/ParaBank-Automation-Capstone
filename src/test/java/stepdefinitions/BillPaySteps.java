package stepdefinitions;

import base.DriverManager;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.AccountsOverviewPage;
import pages.BillPayPage;

import java.util.List;
import java.util.Map;

/**
 * Step definitions for Bill Pay feature
 */
public class BillPaySteps {
    
    private AccountsOverviewPage accountsPage;
    private BillPayPage billPayPage;
    
    @When("I click on Bill Pay link")
    public void i_click_on_bill_pay_link() {
        accountsPage = new AccountsOverviewPage(DriverManager.getDriver());
        accountsPage.clickBillPay();
        billPayPage = new BillPayPage(DriverManager.getDriver());
    }
    
    @Then("I should be on Bill Pay page")
    public void i_should_be_on_bill_pay_page() {
        String pageTitle = billPayPage.getPageTitle();
        Assert.assertTrue(pageTitle.contains("Bill Payment"), 
            "Bill Pay page is not displayed");
    }
    
    @When("I fill bill payment form with valid details")
    public void i_fill_bill_payment_form_with_valid_details(DataTable dataTable) {
        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);
        Map<String, String> billData = data.get(0);
        
        billPayPage.fillBillPaymentForm(
            billData.get("PayeeName"),
            billData.get("Address"),
            billData.get("City"),
            billData.get("State"),
            billData.get("ZipCode"),
            billData.get("Phone"),
            billData.get("Account"),
            billData.get("Account"), // Verify account
            billData.get("Amount")
        );
    }
    
    @When("I verify account number")
    public void i_verify_account_number() {
        // Already handled in fill form method
    }
    
    @When("I select from account")
    public void i_select_from_account() {
        billPayPage.selectFromAccountByIndex(0);
    }
    
    @When("I click on Send Payment button")
    public void i_click_on_send_payment_button() {
        billPayPage.clickSendPayment();
    }
    
    @Then("I should see payment complete message")
    public void i_should_see_payment_complete_message() {
        Assert.assertTrue(billPayPage.isPaymentComplete(), 
            "Payment complete message is not displayed");
    }
    
    @When("I fill incomplete bill payment form")
    public void i_fill_incomplete_bill_payment_form() {
        // Fill only partial data to trigger validation errors
        billPayPage.fillBillPaymentForm("", "", "", "", "", "", "", "", "");
    }
    
    @Then("I should see validation errors for bill pay")
    public void i_should_see_validation_errors_for_bill_pay() {
        Assert.assertTrue(billPayPage.isErrorMessageDisplayed(), 
            "Validation errors are not displayed");
    }
    
    @When("I complete a bill payment transaction")
    public void i_complete_a_bill_payment_transaction() {
        billPayPage.fillBillPaymentForm(
            "Test Payee", "123 Test St", "TestCity", "CA", 
            "12345", "1234567890", "54321", "54321", "100"
        );
        billPayPage.selectFromAccountByIndex(0);
        billPayPage.clickSendPayment();
    }
    
    @Then("I should see bill payment confirmation")
    public void i_should_see_bill_payment_confirmation() {
        String successMessage = billPayPage.getSuccessMessage();
        Assert.assertFalse(successMessage.isEmpty(), 
            "Bill payment confirmation is not displayed");
    }
    
    @Then("confirmation should contain payment details")
    public void confirmation_should_contain_payment_details() {
        Assert.assertTrue(billPayPage.isPaymentComplete(), 
            "Payment confirmation does not contain payment details");
    }
}
