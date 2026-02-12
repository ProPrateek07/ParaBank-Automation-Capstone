package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

/**
 * BillPayPage class for bill payment functionality
 */
public class BillPayPage extends BasePage {
    
    @FindBy(xpath = "//h1[@class='title']")
    private WebElement pageTitle;
    
    @FindBy(name = "payee.name")
    private WebElement payeeNameField;
    
    @FindBy(name = "payee.address.street")
    private WebElement payeeAddressField;
    
    @FindBy(name = "payee.address.city")
    private WebElement payeeCityField;
    
    @FindBy(name = "payee.address.state")
    private WebElement payeeStateField;
    
    @FindBy(name = "payee.address.zipCode")
    private WebElement payeeZipCodeField;
    
    @FindBy(name = "payee.phoneNumber")
    private WebElement payeePhoneField;
    
    @FindBy(name = "payee.accountNumber")
    private WebElement accountNumberField;
    
    @FindBy(name = "verifyAccount")
    private WebElement verifyAccountField;
    
    @FindBy(name = "amount")
    private WebElement amountField;
    
    @FindBy(name = "fromAccountId")
    private WebElement fromAccountDropdown;
    
    @FindBy(xpath = "//input[@value='Send Payment']")
    private WebElement sendPaymentButton;
    
    @FindBy(xpath = "//h1[contains(text(),'Bill Payment Complete')]")
    private WebElement paymentCompleteHeader;
    
    @FindBy(xpath = "//p[contains(text(),'payment of')]")
    private WebElement successMessage;
    
    @FindBy(xpath = "//span[@class='error']")
    private WebElement errorMessage;
    
    /**
     * Constructor
     * @param driver WebDriver instance
     */
    public BillPayPage(WebDriver driver) {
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
     * Fill bill payment form
     */
    public void fillBillPaymentForm(String payeeName, String address, String city,
                                    String state, String zipCode, String phone,
                                    String accountNumber, String verifyAccount,
                                    String amount) {
        enterText(payeeNameField, payeeName);
        enterText(payeeAddressField, address);
        enterText(payeeCityField, city);
        enterText(payeeStateField, state);
        enterText(payeeZipCodeField, zipCode);
        enterText(payeePhoneField, phone);
        enterText(accountNumberField, accountNumber);
        enterText(verifyAccountField, verifyAccount);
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
     * Click send payment button
     */
    public void clickSendPayment() {
        click(sendPaymentButton);
    }
    
    /**
     * Check if payment is complete
     * @return true if complete
     */
    public boolean isPaymentComplete() {
        try {
            return isDisplayed(paymentCompleteHeader);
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
