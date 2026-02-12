package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * UpdateContactInfoPage class for updating contact information
 */
public class UpdateContactInfoPage extends BasePage {
    
    @FindBy(xpath = "//h1[@class='title']")
    private WebElement pageTitle;
    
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
    
    @FindBy(xpath = "//input[@value='Update Profile']")
    private WebElement updateProfileButton;
    
    @FindBy(xpath = "//h1[contains(text(),'Profile Updated')]")
    private WebElement profileUpdatedHeader;
    
    @FindBy(xpath = "//p[contains(text(),'Your updated address and phone number')]")
    private WebElement successMessage;
    
    @FindBy(xpath = "//span[@class='error']")
    private WebElement errorMessage;
    
    /**
     * Constructor
     * @param driver WebDriver instance
     */
    public UpdateContactInfoPage(WebDriver driver) {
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
     * Update contact information
     */
    public void updateContactInfo(String firstName, String lastName, String address,
                                  String city, String state, String zipCode, String phone) {
        enterText(firstNameField, firstName);
        enterText(lastNameField, lastName);
        enterText(addressField, address);
        enterText(cityField, city);
        enterText(stateField, state);
        enterText(zipCodeField, zipCode);
        enterText(phoneNumberField, phone);
    }
    
    /**
     * Click update profile button
     */
    public void clickUpdateProfile() {
        click(updateProfileButton);
    }
    
    /**
     * Get current value of first name field
     * @return First name value
     */
    public String getFirstName() {
        return firstNameField.getAttribute("value");
    }
    
    /**
     * Get current value of phone field
     * @return Phone value
     */
    public String getPhoneNumber() {
        return phoneNumberField.getAttribute("value");
    }
    
    /**
     * Check if profile is updated
     * @return true if updated
     */
    public boolean isProfileUpdated() {
        try {
            return isDisplayed(profileUpdatedHeader);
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
