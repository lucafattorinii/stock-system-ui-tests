package com.qa.stocksystem.pages;

import com.qa.stocksystem.config.TestConfig;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;


public class LoginPage extends BasePage {
    
    // Page Elements
    @FindBy(id = "username")
    private WebElement usernameField;
    
    @FindBy(id = "password")
    private WebElement passwordField;
    
    @FindBy(id = "login-button")
    private WebElement loginButton;
    
    @FindBy(className = "error-message")
    private WebElement errorMessage;
    
    @FindBy(className = "success-message")
    private WebElement successMessage;
    
    @FindBy(id = "remember-me")
    private WebElement rememberMeCheckbox;
    
    @FindBy(linkText = "Forgot Password?")
    private WebElement forgotPasswordLink;
    
    @FindBy(linkText = "Sign Up")
    private WebElement signUpLink;
    
    // Alternative locators if @FindBy doesn't work
    private By usernameFieldBy = By.id("username");
    private By passwordFieldBy = By.id("password");
    private By loginButtonBy = By.id("login-button");
    private By errorMessageBy = By.className("error-message");
    
    public LoginPage(WebDriver driver) {
        super();
        PageFactory.initElements(driver, this);
    }
    
    // Page Actions
    public LoginPage enterUsername(String username) {
        System.out.println(info("Entering username: {}", username);
        try {
            type(usernameField, username);
        } catch (Exception e) {
            // Fallback to direct locator
            type(driver.findElement(usernameFieldBy), username);
        }
        return this;
    }
    
    public LoginPage enterPassword(String password) {
        System.out.println(info("Entering password");
        try {
            type(passwordField, password);
        } catch (Exception e) {
            // Fallback to direct locator
            type(driver.findElement(passwordFieldBy), password);
        }
        return this;
    }
    
    public LoginPage clickLoginButton() {
        System.out.println(info("Clicking login button");
        try {
            click(loginButton);
        } catch (Exception e) {
            // Fallback to direct locator
            click(driver.findElement(loginButtonBy));
        }
        return this;
    }
    
    public LoginPage clickRememberMe() {
        System.out.println(info("Clicking remember me checkbox");
        try {
            click(rememberMeCheckbox);
        } catch (Exception e) {
            // Fallback to direct locator
            click(driver.findElement(By.id("remember-me")));
        }
        return this;
    }
    
    public LoginPage clickForgotPassword() {
        System.out.println(info("Clicking forgot password link");
        try {
            click(forgotPasswordLink);
        } catch (Exception e) {
            // Fallback to direct locator
            click(driver.findElement(By.linkText("Forgot Password?")));
        }
        return this; // Return LoginPage for now
    }
    
    public LoginPage clickSignUp() {
        System.out.println(info("Clicking sign up link");
        try {
            click(signUpLink);
        } catch (Exception e) {
            // Fallback to direct locator
            click(driver.findElement(By.linkText("Sign Up")));
        }
        return this; // Return LoginPage for now
    }
    
    // Combined Actions
    public LoginPage login(String username, String password) {
        System.out.println(info("Attempting login with username: {}", username);
        return enterUsername(username)
                .enterPassword(password)
                .clickLoginButton();
    }
    
    // Validation Methods
    public boolean isLoginButtonEnabled() {
        try {
            return isEnabled(loginButton);
        } catch (Exception e) {
            return isEnabled(driver.findElement(loginButtonBy));
        }
    }
    
    public boolean isErrorMessageDisplayed() {
        try {
            return isDisplayed(errorMessage);
        } catch (Exception e) {
            return isDisplayed(driver.findElement(errorMessageBy));
        }
    }
    
    public String getErrorMessage() {
        try {
            return getText(errorMessage);
        } catch (Exception e) {
            return getText(driver.findElement(errorMessageBy));
        }
    }
    
    public boolean isSuccessMessageDisplayed() {
        try {
            return isDisplayed(successMessage);
        } catch (Exception e) {
            return isDisplayed(driver.findElement(By.className("success-message")));
        }
    }
    
    public String getSuccessMessage() {
        try {
            return getText(successMessage);
        } catch (Exception e) {
            return getText(driver.findElement(By.className("success-message")));
        }
    }
    
    // Page Validation
    public LoginPage verifyLoginPageLoaded() {
        System.out.println(info("Verifying login page is loaded");
        navigateTo(TestConfig.LOGIN_URL);
        
        // Check if key elements are present
        boolean usernamePresent = isDisplayed(driver.findElement(usernameFieldBy));
        boolean passwordPresent = isDisplayed(driver.findElement(passwordFieldBy));
        boolean loginPresent = isDisplayed(driver.findElement(loginButtonBy));
        
        Assert.assertTrue(usernamePresent, "Username field should be displayed");
        Assert.assertTrue(passwordPresent, "Password field should be displayed");
        Assert.assertTrue(loginPresent, "Login button should be displayed");
        
        return this;
    }
    
    // Error Handling
    public LoginPage verifyLoginError(String expectedError) {
        System.out.println(info("Verifying login error message: {}", expectedError);
        assertElementDisplayed(driver.findElement(errorMessageBy));
        assertTextContains(driver.findElement(errorMessageBy), expectedError);
        return this;
    }
    
    public LoginPage verifyLoginSuccess(String expectedSuccess) {
        System.out.println(info("Verifying login success message: {}", expectedSuccess);
        assertElementDisplayed(driver.findElement(By.className("success-message")));
        assertTextContains(driver.findElement(By.className("success-message")), expectedSuccess);
        return this;
    }
}
