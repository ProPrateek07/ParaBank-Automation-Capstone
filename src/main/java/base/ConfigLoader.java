package base;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * ConfigLoader class to load and read configuration properties
 * Implements Singleton pattern to ensure single instance
 */
public class ConfigLoader {
    
    private static ConfigLoader configLoader;
    private Properties properties;
    private static final String CONFIG_FILE_PATH = "config/config.properties";
    
    /**
     * Private constructor to prevent instantiation
     * Loads the properties file during initialization
     */
    private ConfigLoader() {
        properties = new Properties();
        try {
            FileInputStream fis = new FileInputStream(CONFIG_FILE_PATH);
            properties.load(fis);
            fis.close();
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load config.properties file from: " + CONFIG_FILE_PATH);
        }
    }
    
    /**
     * Get singleton instance of ConfigLoader
     * @return ConfigLoader instance
     */
    public static ConfigLoader getInstance() {
        if (configLoader == null) {
            synchronized (ConfigLoader.class) {
                if (configLoader == null) {
                    configLoader = new ConfigLoader();
                }
            }
        }
        return configLoader;
    }
    
    /**
     * Get property value by key
     * @param key Property key
     * @return Property value
     */
    public String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException("Property '" + key + "' not found in config.properties");
        }
        return value;
    }
    
    /**
     * Get application URL
     * @return Application URL
     */
    public String getAppUrl() {
        return getProperty("app.url");
    }
    
    /**
     * Get browser name
     * @return Browser name
     */
    public String getBrowser() {
        return getProperty("browser");
    }
    
    /**
     * Get implicit wait timeout
     * @return Implicit wait in seconds
     */
    public int getImplicitWait() {
        return Integer.parseInt(getProperty("implicit.wait"));
    }
    
    /**
     * Get explicit wait timeout
     * @return Explicit wait in seconds
     */
    public int getExplicitWait() {
        return Integer.parseInt(getProperty("explicit.wait"));
    }
    
    /**
     * Get page load timeout
     * @return Page load timeout in seconds
     */
    public int getPageLoadTimeout() {
        return Integer.parseInt(getProperty("page.load.timeout"));
    }
    
    /**
     * Get valid username
     * @return Valid username
     */
    public String getValidUsername() {
        return getProperty("valid.username");
    }
    
    /**
     * Get valid password
     * @return Valid password
     */
    public String getValidPassword() {
        return getProperty("valid.password");
    }
}
