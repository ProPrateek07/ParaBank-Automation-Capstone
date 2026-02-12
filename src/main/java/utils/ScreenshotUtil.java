package utils;

import base.DriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * ScreenshotUtil class for capturing and saving screenshots
 */
public class ScreenshotUtil {
    
    private static final String SCREENSHOT_DIR = "screenshots/";
    
    /**
     * Capture screenshot and save to file
     * @param fileName Name of the screenshot file
     * @return Path to the saved screenshot
     */
    public static String captureScreenshot(String fileName) {
        try {
            // Create screenshots directory if it doesn't exist
            File directory = new File(SCREENSHOT_DIR);
            if (!directory.exists()) {
                directory.mkdirs();
            }
            
            // Add timestamp to filename
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String screenshotName = fileName + "_" + timestamp + ".png";
            
            // Capture screenshot
            TakesScreenshot screenshot = (TakesScreenshot) DriverManager.getDriver();
            File source = screenshot.getScreenshotAs(OutputType.FILE);
            
            // Save screenshot
            String destinationPath = SCREENSHOT_DIR + screenshotName;
            File destination = new File(destinationPath);
            FileUtils.copyFile(source, destination);
            
            System.out.println("Screenshot captured: " + destinationPath);
            return destinationPath;
            
        } catch (IOException e) {
            System.err.println("Failed to capture screenshot: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Capture screenshot for failed scenarios
     * @param scenarioName Name of the failed scenario
     * @return Path to the saved screenshot
     */
    public static String captureFailureScreenshot(String scenarioName) {
        String formattedName = scenarioName.replaceAll("[^a-zA-Z0-9]", "_");
        return captureScreenshot("FAILED_" + formattedName);
    }
}
