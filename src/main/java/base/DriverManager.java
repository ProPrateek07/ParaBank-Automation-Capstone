package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import java.time.Duration;

/**
 * DriverManager class for managing WebDriver instances
 * Uses ThreadLocal to support parallel execution
 */
public class DriverManager {
    
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    private static ConfigLoader config = ConfigLoader.getInstance();
    
    /**
     * Initialize WebDriver based on browser configuration
     */
    public static void initializeDriver() {
        String browser = config.getBrowser().toLowerCase();
        
        switch (browser) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--start-maximized");
                chromeOptions.addArguments("--disable-notifications");
                chromeOptions.addArguments("--disable-popup-blocking");
                driver.set(new ChromeDriver(chromeOptions));
                break;
                
            case "edge":
                WebDriverManager.edgedriver().setup();
                EdgeOptions edgeOptions = new EdgeOptions();
                edgeOptions.addArguments("--start-maximized");
                edgeOptions.addArguments("--disable-notifications");
                driver.set(new EdgeDriver(edgeOptions));
                break;
                
            default:
                throw new RuntimeException("Unsupported browser: " + browser);
        }
        
        // Set timeouts
        getDriver().manage().timeouts()
            .implicitlyWait(Duration.ofSeconds(config.getImplicitWait()));
        getDriver().manage().timeouts()
            .pageLoadTimeout(Duration.ofSeconds(config.getPageLoadTimeout()));
    }
    
    /**
     * Get the WebDriver instance
     * @return WebDriver instance
     */
    public static WebDriver getDriver() {
        if (driver.get() == null) {
            throw new RuntimeException("WebDriver is not initialized. Call initializeDriver() first.");
        }
        return driver.get();
    }
    
    /**
     * Quit and remove WebDriver instance
     */
    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
    
    /**
     * Navigate to application URL
     */
    public static void navigateToApp() {
        getDriver().get(config.getAppUrl());
    }
}
