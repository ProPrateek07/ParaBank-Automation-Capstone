package stepdefinitions;

import base.DriverManager;
import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.AccountsOverviewPage;

/**
 * Step definitions for Accounts Overview feature
 */
public class AccountsOverviewSteps {
    
    private AccountsOverviewPage accountsPage;
    
    @Then("I should be on Accounts Overview page")
    public void i_should_be_on_accounts_overview_page() {
        accountsPage = new AccountsOverviewPage(DriverManager.getDriver());
        Assert.assertTrue(accountsPage.isUserLoggedIn(), 
            "User is not on Accounts Overview page");
    }
    
    @Then("I should see account overview title")
    public void i_should_see_account_overview_title() {
        String title = accountsPage.getAccountsPageTitle();
        Assert.assertTrue(title.contains("Accounts Overview"), 
            "Account overview title is not displayed");
    }
    
    @Then("I should see account table")
    public void i_should_see_account_table() {
        Assert.assertTrue(accountsPage.isAccountTableDisplayed(), 
            "Account table is not displayed");
    }
    
    @When("I am on Accounts Overview page")
    public void i_am_on_accounts_overview_page() {
        accountsPage = new AccountsOverviewPage(DriverManager.getDriver());
        Assert.assertTrue(accountsPage.isUserLoggedIn(), 
            "User is not logged in");
    }
    
    @Then("I should see my account numbers")
    public void i_should_see_my_account_numbers() {
        int accountCount = accountsPage.getAccountCount();
        Assert.assertTrue(accountCount > 0, 
            "No accounts are displayed");
    }
    
    @Then("I should see account balances")
    public void i_should_see_account_balances() {
        Assert.assertTrue(accountsPage.isAccountTableDisplayed(), 
            "Account balances are not displayed");
    }
    
    @Then("I should see total balance")
    public void i_should_see_total_balance() {
        String totalBalance = accountsPage.getTotalBalance();
        Assert.assertFalse(totalBalance.isEmpty(), 
            "Total balance is not displayed");
    }
}
