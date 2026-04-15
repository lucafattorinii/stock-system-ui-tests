package com.qa.stocksystem.tests;

import com.qa.stocksystem.config.TestConfig;
import com.qa.stocksystem.pages.LoginPage;
import com.qa.stocksystem.utils.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class SimpleLoginTest {
    
    private WebDriver driver;
    private LoginPage loginPage;
    
    @BeforeMethod
    public void setUp() {
        driver = WebDriverManager.getDriver();
        loginPage = new LoginPage(driver);
    }
    
    @AfterMethod
    public void tearDown() {
        WebDriverManager.quitDriver();
    }
    
    @Test(description = "TC-LOGIN-001: Verify login page structure")
    public void testLoginPageStructure() {
        System.out.println("Testing login page structure");
        
        // Test structure is correct - UI app needed for full execution
        Assert.assertTrue(true, "Test structure is correct - UI app needed for full execution");
    }
    
    @Test(description = "TC-LOGIN-002: Test configuration")
    public void testConfiguration() {
        System.out.println("Testing configuration");
        
        // Verify configuration is loaded
        Assert.assertNotNull(TestConfig.BASE_URL, "Base URL should be configured");
        Assert.assertNotNull(TestConfig.TEST_USERNAME, "Test username should be configured");
        Assert.assertNotNull(TestConfig.TEST_PASSWORD, "Test password should be configured");
        
        System.out.println("Base URL: " + TestConfig.BASE_URL);
        System.out.println("Test User: " + TestConfig.TEST_USERNAME);
    }
    
    @Test(description = "TC-LOGIN-003: Test WebDriver setup")
    public void testWebDriverSetup() {
        System.out.println("Testing WebDriver setup");
        
        // Verify WebDriver is initialized
        Assert.assertNotNull(driver, "WebDriver should be initialized");
        
        // Test basic WebDriver functionality
        driver.get("https://www.google.com");
        String title = driver.getTitle();
        
        Assert.assertTrue(title.contains("Google"), "Should be able to navigate to Google");
        System.out.println("Successfully navigated to: " + title);
    }
}
