package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.WaitUtils;

import java.time.Duration;

/**
 * BasePage class containing common methods for all page objects
 * All page classes should extend this class
 */
public class BasePage {
    
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected WaitUtils waitUtils;
    
    /**
     * Constructor to initialize page elements
     * @param driver WebDriver instance
     */
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, 
            Duration.ofSeconds(ConfigLoader.getInstance().getExplicitWait()));
        this.waitUtils = new WaitUtils(driver);
        PageFactory.initElements(driver, this);
    }
    
    /**
     * Click on web element
     * @param element WebElement to click
     */
    protected void click(WebElement element) {
        waitUtils.waitForElementToBeClickable(element);
        element.click();
    }
    
    /**
     * Enter text in web element
     * @param element WebElement to enter text
     * @param text Text to enter
     */
    protected void enterText(WebElement element, String text) {
        waitUtils.waitForElementToBeVisible(element);
        element.clear();
        element.sendKeys(text);
    }
    
    /**
     * Get text from web element
     * @param element WebElement to get text from
     * @return Text from element
     */
    protected String getText(WebElement element) {
        waitUtils.waitForElementToBeVisible(element);
        return element.getText();
    }
    
    /**
     * Check if element is displayed
     * @param element WebElement to check
     * @return true if displayed, false otherwise
     */
    protected boolean isDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Check if element is enabled
     * @param element WebElement to check
     * @return true if enabled, false otherwise
     */
    protected boolean isEnabled(WebElement element) {
        try {
            return element.isEnabled();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Get page title
     * @return Page title
     */
    public String getPageTitle() {
        return driver.getTitle();
    }
    
    /**
     * Get current URL
     * @return Current URL
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
