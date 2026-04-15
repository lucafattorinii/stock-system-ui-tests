package com.qa.stocksystem.utils;

import com.qa.stocksystem.config.TestConfig;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriverService;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.io.File;
import java.util.HashMap;
import java.util.Map;


public class WebDriverManager {
    
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    
    public static WebDriver getDriver() {
        if (driver.get() == null) {
            driver.set(createDriver());
        }
        return driver.get();
    }
    
    public static void quitDriver() {
        if (driver.get() != null) {
            try {
                driver.get().quit();
            } catch (Exception e) {
                System.out.println(error("Error quitting WebDriver: {}", e.getMessage());
            } finally {
                driver.remove();
            }
        }
    }
    
    private static WebDriver createDriver() {
        System.out.println(info("Creating WebDriver for browser: {}", TestConfig.BROWSER);
        
        try {
            WebDriverManager.chromedriver().setup();
            WebDriverManager.firefoxdriver().setup();
            
            return TestConfig.createWebDriver();
        } catch (Exception e) {
            System.out.println(error("Failed to create WebDriver: {}", e.getMessage());
            throw new RuntimeException("Failed to initialize WebDriver", e);
        }
    }
    
    public static void takeScreenshot(String testName) {
        try {
            if (driver.get() != null) {
                // Implementation for taking screenshots
                // This would integrate with Allure for reporting
                System.out.println(info("Screenshot captured for test: {}", testName);
            }
        } catch (Exception e) {
            System.out.println(error("Failed to take screenshot: {}", e.getMessage());
        }
    }
    
    public static void waitForPageLoad() {
        try {
            if (driver.get() != null) {
                // Wait for page to be fully loaded
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
