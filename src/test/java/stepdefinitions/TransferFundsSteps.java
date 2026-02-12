package stepdefinitions;

import base.DriverManager;
import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.AccountsOverviewPage;
import pages.TransferFundsPage;

/**
 * Step definitions for Transfer Funds feature
 */
public class TransferFundsSteps {
    
    private AccountsOverviewPage accountsPage;
    private TransferFundsPage transferPage;
    
    @When("I click on Transfer Funds link")
    public void i_click_on_transfer_funds_link() {
        accountsPage = new AccountsOverviewPage(DriverManager.getDriver());
        accountsPage.clickTransferFunds();
        transferPage = new TransferFundsPage(DriverManager.getDriver());
    }
    
    @Then("I should be on Transfer Funds page")
    public void i_should_be_on_transfer_funds_page() {
        String pageTitle = transferPage.getPageTitle();
        Assert.assertTrue(pageTitle.contains("Transfer Funds"), 
            "Transfer Funds page is not displayed");
    }
    
    @When("I enter transfer amount {string}")
    public void i_enter_transfer_amount(String amount) {
        transferPage.enterAmount(amount);
    }
    
    @When("I select source and destination accounts")
    public void i_select_source_and_destination_accounts() {
        transferPage.selectFromAccountByIndex(0);
        transferPage.selectToAccountByIndex(1);
    }
    
    @When("I click on Transfer button")
    public void i_click_on_transfer_button() {
        transferPage.clickTransfer();
    }
    
    @Then("I should see transfer complete message")
    public void i_should_see_transfer_complete_message() {
        Assert.assertTrue(transferPage.isTransferComplete(), 
            "Transfer complete message is not displayed");
    }
    
    @Then("I should see error message for invalid amount")
    public void i_should_see_error_message_for_invalid_amount() {
        Assert.assertTrue(transferPage.isErrorMessageDisplayed(), 
            "Error message for invalid amount is not displayed");
    }
    
    @When("I transfer {string} from account {int} to account {int}")
    public void i_transfer_from_account_to_account(String amount, int fromIndex, int toIndex) {
        transferPage.transferFunds(amount, fromIndex, toIndex);
    }
    
    @Then("I should see transfer complete confirmation")
    public void i_should_see_transfer_complete_confirmation() {
        String successMessage = transferPage.getSuccessMessage();
        Assert.assertTrue(successMessage.contains("transferred"), 
            "Transfer confirmation message is not displayed");
    }
}
