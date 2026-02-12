package hooks;

import base.DriverManager;
import io.cucumber.java.*;
import utils.ScreenshotUtil;

/**
 * Hooks class for Before and After scenario execution
 */
public class Hooks {
    
    /**
     * Execute before each scenario
     */
    @Before
    public void setUp() {
        System.out.println("=== Starting Test Scenario ===");
        DriverManager.initializeDriver();
    }
    
    /**
     * Execute after each scenario
     * @param scenario Scenario object
     */
    @After
    public void tearDown(Scenario scenario) {
        // Capture screenshot if scenario fails
        if (scenario.isFailed()) {
            String scenarioName = scenario.getName();
            System.out.println("Scenario Failed: " + scenarioName);
            ScreenshotUtil.captureFailureScreenshot(scenarioName);
        }
        
        System.out.println("=== Test Scenario Completed: " + scenario.getStatus() + " ===");
        
        // Quit driver
        DriverManager.quitDriver();
    }
    
    /**
     * Execute before all scenarios (once)
     */
    @BeforeAll
    public static void beforeAll() {
        System.out.println("===============================================");
        System.out.println("ParaBank Automation Test Execution Started");
        System.out.println("===============================================");
    }
    
    /**
     * Execute after all scenarios (once)
     */
    @AfterAll
    public static void afterAll() {
        System.out.println("===============================================");
        System.out.println("ParaBank Automation Test Execution Completed");
        System.out.println("===============================================");
    }
}
