package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * LoginPage class containing all elements and methods for Login page
 */
public class LoginPage extends BasePage {
    
    // Page Elements using @FindBy annotation
    @FindBy(name = "username")
    private WebElement usernameField;
    
    @FindBy(name = "password")
    private WebElement passwordField;
    
    @FindBy(xpath = "//input[@value='Log In']")
    private WebElement loginButton;
    
    @FindBy(linkText = "Register")
    private WebElement registerLink;
    
    @FindBy(linkText = "Forgot login info?")
    private WebElement forgotLoginLink;
    
    @FindBy(className = "error")
    private WebElement errorMessage;
    
    @FindBy(xpath = "//div[@id='leftPanel']//h2")
    private WebElement customerLoginHeader;
    
    @FindBy(xpath = "//p[@class='error']")
    private WebElement loginError;
    
    /**
     * Constructor
     * @param driver WebDriver instance
     */
    public LoginPage(WebDriver driver) {
        super(driver);
    }
    
    /**
     * Enter username
     * @param username Username to enter
     */
    public void enterUsername(String username) {
        enterText(usernameField, username);
    }
    
    /**
     * Enter password
     * @param password Password to enter
     */
    public void enterPassword(String password) {
        enterText(passwordField, password);
    }
    
    /**
     * Click on Login button
     */
    public void clickLoginButton() {
        click(loginButton);
    }
    
    /**
     * Perform login with credentials
     * @param username Username
     * @param password Password
     */
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }
    
    /**
     * Click on Register link
     */
    public void clickRegisterLink() {
        click(registerLink);
    }
    
    /**
     * Verify username field is displayed
     * @return true if displayed
     */
    public boolean isUsernameFieldDisplayed() {
        return isDisplayed(usernameField);
    }
    
    /**
     * Verify password field is displayed
     * @return true if displayed
     */
    public boolean isPasswordFieldDisplayed() {
        return isDisplayed(passwordField);
    }
    
    /**
     * Verify login button is displayed
     * @return true if displayed
     */
    public boolean isLoginButtonDisplayed() {
        return isDisplayed(loginButton);
    }
    
    /**
     * Verify register link is displayed
     * @return true if displayed
     */
    public boolean isRegisterLinkDisplayed() {
        return isDisplayed(registerLink);
    }
    
    /**
     * Verify forgot login link is displayed
     * @return true if displayed
     */
    public boolean isForgotLoginLinkDisplayed() {
        return isDisplayed(forgotLoginLink);
    }
    
    /**
     * Get error message text
     * @return Error message text
     */
    public String getErrorMessage() {
        try {
            return getText(loginError);
        } catch (Exception e) {
            return "";
        }
    }
    
    /**
     * Verify error message is displayed
     * @return true if error is displayed
     */
    public boolean isErrorMessageDisplayed() {
        try {
            return isDisplayed(loginError);
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Get customer login header text
     * @return Header text
     */
    public String getCustomerLoginHeader() {
        return getText(customerLoginHeader);
    }
}
