package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * RegistrationPage class for user registration
 */
public class RegistrationPage extends BasePage {
    
    @FindBy(id = "customer.firstName")
    private WebElement firstNameField;
    
    @FindBy(id = "customer.lastName")
    private WebElement lastNameField;
    
    @FindBy(id = "customer.address.street")
    private WebElement addressField;
    
    @FindBy(id = "customer.address.city")
    private WebElement cityField;
    
    @FindBy(id = "customer.address.state")
    private WebElement stateField;
    
    @FindBy(id = "customer.address.zipCode")
    private WebElement zipCodeField;
    
    @FindBy(id = "customer.phoneNumber")
    private WebElement phoneNumberField;
    
    @FindBy(id = "customer.ssn")
    private WebElement ssnField;
    
    @FindBy(id = "customer.username")
    private WebElement usernameField;
    
    @FindBy(id = "customer.password")
    private WebElement passwordField;
    
    @FindBy(id = "repeatedPassword")
    private WebElement confirmPasswordField;
    
    @FindBy(xpath = "//input[@value='Register']")
    private WebElement registerButton;
    
    @FindBy(xpath = "//div[@id='rightPanel']//h1")
    private WebElement pageHeader;
    
    @FindBy(xpath = "//p[contains(text(),'Your account was created successfully')]")
    private WebElement successMessage;
    
    @FindBy(xpath = "//span[@class='error']")
    private WebElement errorMessage;
    
    /**
     * Constructor
     * @param driver WebDriver instance
     */
    public RegistrationPage(WebDriver driver) {
        super(driver);
    }
    
    /**
     * Fill registration form
     */
    public void fillRegistrationForm(String firstName, String lastName, String address,
                                     String city, String state, String zipCode,
                                     String phone, String ssn, String username,
                                     String password, String confirmPassword) {
        enterText(firstNameField, firstName);
        enterText(lastNameField, lastName);
        enterText(addressField, address);
        enterText(cityField, city);
        enterText(stateField, state);
        enterText(zipCodeField, zipCode);
        enterText(phoneNumberField, phone);
        enterText(ssnField, ssn);
        enterText(usernameField, username);
        enterText(passwordField, password);
        enterText(confirmPasswordField, confirmPassword);
    }
    
    /**
     * Click register button
     */
    public void clickRegister() {
        click(registerButton);
    }
    
    /**
     * Get page header
     * @return Header text
     */
    public String getPageHeader() {
        return getText(pageHeader);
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
     * Check if success message is displayed
     * @return true if displayed
     */
    public boolean isSuccessMessageDisplayed() {
        try {
            return isDisplayed(successMessage);
        } catch (Exception e) {
            return false;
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
