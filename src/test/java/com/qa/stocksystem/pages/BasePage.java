package com.qa.stocksystem.pages;

import com.qa.stocksystem.config.TestConfig;
import com.qa.stocksystem.utils.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;


public class BasePage {
    
    protected WebDriver driver;
    protected WebDriverWait wait;
    
    public BasePage() {
        this.driver = WebDriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TestConfig.EXPLICIT_WAIT));
    }
    
    // Navigation Methods
    public void navigateTo(String url) {
        System.out.println(info("Navigating to URL: {}", url);
        driver.get(url);
        waitForPageLoad();
    }
    
    public void refreshPage() {
        System.out.println(info("Refreshing page");
        driver.navigate().refresh();
        waitForPageLoad();
    }
    
    // Wait Methods
    public void waitForElementVisible(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
    }
    
    public void waitForElementClickable(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }
    
    public void waitForElementPresent(By locator) {
        wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }
    
    public void waitForTextPresent(WebElement element, String text) {
        wait.until(ExpectedConditions.textToBePresentInElement(element, text));
    }
    
    // Element Interaction Methods
    public void click(WebElement element) {
        System.out.println(info("Clicking element: {}", element);
        waitForElementClickable(element);
        element.click();
    }
    
    public void type(WebElement element, String text) {
        System.out.println(info("Typing '{}' into element: {}", text, element);
        waitForElementVisible(element);
        element.clear();
        element.sendKeys(text);
    }
    
    public String getText(WebElement element) {
        waitForElementVisible(element);
        String text = element.getText();
        System.out.println(info("Getting text from element: {} - Text: {}", element, text);
        return text;
    }
    
    public boolean isDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (Exception e) {
            System.out.println(debug("Element not displayed: {}", element);
            return false;
        }
    }
    
    public boolean isEnabled(WebElement element) {
        try {
            return element.isEnabled();
        } catch (Exception e) {
            System.out.println(debug("Element not enabled: {}", element);
            return false;
        }
    }
    
    // Assertion Methods
    public void assertElementDisplayed(WebElement element) {
        Assert.assertTrue(isDisplayed(element), "Element should be displayed: " + element);
    }
    
    public void assertElementNotDisplayed(WebElement element) {
        Assert.assertFalse(isDisplayed(element), "Element should not be displayed: " + element);
    }
    
    public void assertTextEquals(WebElement element, String expectedText) {
        String actualText = getText(element);
        Assert.assertEquals(actualText, expectedText, 
            String.format("Expected text '%s' but got '%s'", expectedText, actualText));
    }
    
    public void assertTextContains(WebElement element, String expectedText) {
        String actualText = getText(element);
        Assert.assertTrue(actualText.contains(expectedText), 
            String.format("Text '%s' should contain '%s'", actualText, expectedText));
    }
    
    // Utility Methods
    public void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }
    
    public void waitForPageLoad() {
        WebDriverManager.waitForPageLoad();
    }
    
    public String getPageTitle() {
        return driver.getTitle();
    }
    
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
    
    // JavaScript Methods
    public void clickWithJS(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }
    
    public void scrollToEnd() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }
    
    public void scrollToTop() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
    }
}
