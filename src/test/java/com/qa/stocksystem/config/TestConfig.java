package com.qa.stocksystem.config;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.safari.SafariDriver;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;


public class TestConfig {
    
    // Test Configuration
    public static final String BASE_URL = System.getProperty("baseUrl", "http://localhost:3000");
    public static final String BROWSER = System.getProperty("browser", "chrome");
    public static final boolean HEADLESS = Boolean.parseBoolean(System.getProperty("headless", "false"));
    public static final int IMPLICIT_WAIT = 10;
    public static final int PAGE_LOAD_TIMEOUT = 30;
    public static final int EXPLICIT_WAIT = 15;
    
    // Test Data
    public static final String TEST_USERNAME = "testuser";
    public static final String TEST_PASSWORD = "password123";
    public static final String TEST_EMAIL = "test@example.com";
    public static final String TEST_FIRST_NAME = "Test";
    public static final String TEST_LAST_NAME = "User";
    
    // URLs
    public static final String LOGIN_URL = BASE_URL + "/login";
    public static final String DASHBOARD_URL = BASE_URL + "/dashboard";
    public static final String PRODUCTS_URL = BASE_URL + "/products";
    public static final String SUPPLIERS_URL = BASE_URL + "/suppliers";
    
    // WebDriver Configuration
    public static WebDriver createWebDriver() {
        WebDriver driver;
        
        switch (BROWSER.toLowerCase()) {
            case "chrome":
                driver = createChromeDriver();
                break;
            case "firefox":
                driver = createFirefoxDriver();
                break;
            case "safari":
                driver = createSafariDriver();
                break;
            default:
                System.out.println("WARN: Browser not specified or not supported. Using Chrome as default.");
                driver = createChromeDriver();
        }
        
        configureWebDriver(driver);
        return driver;
    }
    
    private static WebDriver createChromeDriver() {
        ChromeOptions options = new ChromeOptions();
        
        if (HEADLESS) {
            options.addArguments("--headless");
        }
        
        // Common Chrome options
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--window-size=1920,1080");
        options.addArguments("--remote-allow-origins=*");
        
        // Disable notifications
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.default_content_setting_values.notifications", 2);
        prefs.put("profile.default_content_settings.popups", 0);
        options.setExperimentalOption("prefs", prefs);
        
        return new ChromeDriver(options);
    }
    
    private static WebDriver createFirefoxDriver() {
        FirefoxOptions options = new FirefoxOptions();
        
        if (HEADLESS) {
            options.addArguments("-headless");
        }
        
        options.addArguments("--width=1920");
        options.addArguments("--height=1080");
        
        return new FirefoxDriver(options);
    }
    
    private static WebDriver createSafariDriver() {
        return new SafariDriver();
    }
    
    private static void configureWebDriver(WebDriver driver) {
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(IMPLICIT_WAIT));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(PAGE_LOAD_TIMEOUT));
        driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(EXPLICIT_WAIT));
    }
    
    // Environment-specific configurations
    public static boolean isProduction() {
        return BASE_URL.contains("production") || BASE_URL.contains("prod");
    }
    
    public static boolean isDevelopment() {
        return BASE_URL.contains("localhost") || BASE_URL.contains("dev");
    }
}
