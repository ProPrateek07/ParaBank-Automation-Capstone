package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

/**
 * AccountsOverviewPage class for account overview functionality
 */
public class AccountsOverviewPage extends BasePage {
    
    @FindBy(xpath = "//h1[@class='title']")
    private WebElement pageTitle;
    
    @FindBy(xpath = "//table[@id='accountTable']")
    private WebElement accountTable;
    
    @FindBy(xpath = "//table[@id='accountTable']//tbody//tr")
    private List<WebElement> accountRows;
    
    @FindBy(xpath = "//td[@colspan='3']//b[contains(text(),'$')]")
    private WebElement totalBalance;
    
    @FindBy(linkText = "Transfer Funds")
    private WebElement transferFundsLink;
    
    @FindBy(linkText = "Bill Pay")
    private WebElement billPayLink;
    
    @FindBy(linkText = "Update Contact Info")
    private WebElement updateContactInfoLink;
    
    @FindBy(linkText = "Log Out")
    private WebElement logoutLink;
    
    @FindBy(xpath = "//p[@class='smallText']")
    private WebElement welcomeMessage;
    
    /**
     * Constructor
     * @param driver WebDriver instance
     */
    public AccountsOverviewPage(WebDriver driver) {
        super(driver);
    }
    
    /**
     * Get page title
     * @return Page title text
     */
    public String getAccountsPageTitle() {
        return getText(pageTitle);
    }
    
    /**
     * Check if account table is displayed
     * @return true if displayed
     */
    public boolean isAccountTableDisplayed() {
        return isDisplayed(accountTable);
    }
    
    /**
     * Get number of accounts
     * @return Number of account rows
     */
    public int getAccountCount() {
        return accountRows.size();
    }
    
    /**
     * Get total balance
     * @return Total balance text
     */
    public String getTotalBalance() {
        try {
            return getText(totalBalance);
        } catch (Exception e) {
            return "";
        }
    }
    
    /**
     * Click Transfer Funds link
     */
    public void clickTransferFunds() {
        click(transferFundsLink);
    }
    
    /**
     * Click Bill Pay link
     */
    public void clickBillPay() {
        click(billPayLink);
    }
    
    /**
     * Click Update Contact Info link
     */
    public void clickUpdateContactInfo() {
        click(updateContactInfoLink);
    }
    
    /**
     * Click Logout link
     */
    public void clickLogout() {
        click(logoutLink);
    }
    
    /**
     * Get welcome message
     * @return Welcome message text
     */
    public String getWelcomeMessage() {
        try {
            return getText(welcomeMessage);
        } catch (Exception e) {
            return "";
        }
    }
    
    /**
     * Verify user is logged in
     * @return true if logged in
     */
    public boolean isUserLoggedIn() {
        return isDisplayed(logoutLink);
    }
}
