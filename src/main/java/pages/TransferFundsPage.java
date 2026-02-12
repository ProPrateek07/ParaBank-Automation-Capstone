package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

/**
 * TransferFundsPage class for fund transfer functionality
 */
public class TransferFundsPage extends BasePage {
    
    @FindBy(xpath = "//h1[@class='title']")
    private WebElement pageTitle;
    
    @FindBy(id = "amount")
    private WebElement amountField;
    
    @FindBy(id = "fromAccountId")
    private WebElement fromAccountDropdown;
    
    @FindBy(id = "toAccountId")
    private WebElement toAccountDropdown;
    
    @FindBy(xpath = "//input[@value='Transfer']")
    private WebElement transferButton;
    
    @FindBy(xpath = "//h1[contains(text(),'Transfer Complete')]")
    private WebElement transferCompleteHeader;
    
    @FindBy(xpath = "//p[contains(text(),'has been transferred')]")
    private WebElement successMessage;
    
    @FindBy(xpath = "//p[@class='error']")
    private WebElement errorMessage;
    
    /**
     * Constructor
     * @param driver WebDriver instance
     */
    public TransferFundsPage(WebDriver driver) {
        super(driver);
    }
    
    /**
     * Get page title
     * @return Page title text
     */
    public String getPageTitle() {
        return getText(pageTitle);
    }
    
    /**
     * Enter transfer amount
     * @param amount Amount to transfer
     */
    public void enterAmount(String amount) {
        enterText(amountField, amount);
    }
    
    /**
     * Select from account by index
     * @param index Account index
     */
    public void selectFromAccountByIndex(int index) {
        Select select = new Select(fromAccountDropdown);
        select.selectByIndex(index);
    }
    
    /**
     * Select to account by index
     * @param index Account index
     */
    public void selectToAccountByIndex(int index) {
        Select select = new Select(toAccountDropdown);
        select.selectByIndex(index);
    }
    
    /**
     * Click transfer button
     */
    public void clickTransfer() {
        click(transferButton);
    }
    
    /**
     * Perform fund transfer
     * @param amount Amount to transfer
     * @param fromAccountIndex From account index
     * @param toAccountIndex To account index
     */
    public void transferFunds(String amount, int fromAccountIndex, int toAccountIndex) {
        enterAmount(amount);
        selectFromAccountByIndex(fromAccountIndex);
        selectToAccountByIndex(toAccountIndex);
        clickTransfer();
    }
    
    /**
     * Check if transfer is complete
     * @return true if complete
     */
    public boolean isTransferComplete() {
        try {
            return isDisplayed(transferCompleteHeader);
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Get success message
     * @return Success message text
     */
    public String getSuccessMessage() {
        try {
            return getText(successMessage);
        } catch (Exception e) {
            return "";
        }
    }
    
    /**
     * Get error message
     * @return Error message text
     */
    public String getErrorMessage() {
        try {
            return getText(errorMessage);
        } catch (Exception e) {
            return "";
        }
    }
    
    /**
     * Check if error message is displayed
     * @return true if displayed
     */
    public boolean isErrorMessageDisplayed() {
        try {
            return isDisplayed(errorMessage);
        } catch (Exception e) {
            return false;
        }
    }
}
