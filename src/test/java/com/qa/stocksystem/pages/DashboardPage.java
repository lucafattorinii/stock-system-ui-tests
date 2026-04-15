package com.qa.stocksystem.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;


public class DashboardPage extends BasePage {
    
    // Page Elements
    @FindBy(className = "welcome-message")
    private WebElement welcomeMessage;
    
    @FindBy(className = "user-info")
    private WebElement userInfo;
    
    @FindBy(id = "logout-button")
    private WebElement logoutButton;
    
    @FindBy(id = "profile-link")
    private WebElement profileLink;
    
    @FindBy(id = "products-menu")
    private WebElement productsMenu;
    
    @FindBy(id = "suppliers-menu")
    private WebElement suppliersMenu;
    
    @FindBy(id = "orders-menu")
    private WebElement ordersMenu;
    
    @FindBy(id = "reports-menu")
    private WebElement reportsMenu;
    
    @FindBy(className = "stats-card")
    private WebElement statsCard;
    
    // Alternative locators
    private By welcomeMessageBy = By.className("welcome-message");
    private By userInfoBy = By.className("user-info");
    private By logoutButtonBy = By.id("logout-button");
    
    public DashboardPage(WebDriver driver) {
        super();
        PageFactory.initElements(driver, this);
    }
    
    // Page Actions
    public DashboardPage clickLogout() {
        System.out.println(info("Clicking logout button");
        try {
            click(logoutButton);
        } catch (Exception e) {
            click(driver.findElement(logoutButtonBy));
        }
        return this;
    }
    
    public ProductsPage clickProductsMenu() {
        System.out.println(info("Clicking products menu");
        try {
            click(productsMenu);
        } catch (Exception e) {
            click(driver.findElement(By.id("products-menu")));
        }
        return new ProductsPage(driver);
    }
    
    public SuppliersPage clickSuppliersMenu() {
        System.out.println(info("Clicking suppliers menu");
        try {
            click(suppliersMenu);
        } catch (Exception e) {
            click(driver.findElement(By.id("suppliers-menu")));
        }
        return new SuppliersPage(driver);
    }
    
    public OrdersPage clickOrdersMenu() {
        System.out.println(info("Clicking orders menu");
        try {
            click(ordersMenu);
        } catch (Exception e) {
            click(driver.findElement(By.id("orders-menu")));
        }
        return new OrdersPage(driver);
    }
    
    public ReportsPage clickReportsMenu() {
        System.out.println(info("Clicking reports menu");
        try {
            click(reportsMenu);
        } catch (Exception e) {
            click(driver.findElement(By.id("reports-menu")));
        }
        return new ReportsPage(driver);
    }
    
    public ProfilePage clickProfileLink() {
        System.out.println(info("Clicking profile link");
        try {
            click(profileLink);
        } catch (Exception e) {
            click(driver.findElement(By.id("profile-link")));
        }
        return new ProfilePage(driver);
    }
    
    // Validation Methods
    public boolean isWelcomeMessageDisplayed() {
        try {
            return isDisplayed(welcomeMessage);
        } catch (Exception e) {
            return isDisplayed(driver.findElement(welcomeMessageBy));
        }
    }
    
    public String getWelcomeMessage() {
        try {
            return getText(welcomeMessage);
        } catch (Exception e) {
            return getText(driver.findElement(welcomeMessageBy));
        }
    }
    
    public String getUserInfo() {
        try {
            return getText(userInfo);
        } catch (Exception e) {
            return getText(driver.findElement(userInfoBy));
        }
    }
    
    public boolean isLogoutButtonDisplayed() {
        try {
            return isDisplayed(logoutButton);
        } catch (Exception e) {
            return isDisplayed(driver.findElement(logoutButtonBy));
        }
    }
    
    public boolean isMenuDisplayed(String menu) {
        By menuBy = By.id(menu + "-menu");
        return isDisplayed(driver.findElement(menuBy));
    }
    
    // Page Validation
    public DashboardPage verifyDashboardLoaded() {
        System.out.println(info("Verifying dashboard page is loaded");
        navigateTo(TestConfig.DASHBOARD_URL);
        
        // Check if key elements are present
        boolean welcomePresent = isDisplayed(driver.findElement(welcomeMessageBy));
        boolean userPresent = isDisplayed(driver.findElement(userInfoBy));
        boolean logoutPresent = isDisplayed(driver.findElement(logoutButtonBy));
        
        Assert.assertTrue(welcomePresent, "Welcome message should be displayed");
        Assert.assertTrue(userPresent, "User info should be displayed");
        Assert.assertTrue(logoutPresent, "Logout button should be displayed");
        
        return this;
    }
    
    public DashboardPage verifyUserLoggedIn(String username) {
        System.out.println(info("Verifying user is logged in: {}", username);
        assertElementDisplayed(driver.findElement(welcomeMessageBy));
        
        String welcomeText = getWelcomeMessage();
        Assert.assertTrue(welcomeText.contains(username), 
            String.format("Welcome message should contain username '%s'", username));
        
        return this;
    }
    
    // Logout Flow
    public LoginPage logout() {
        System.out.println(info("Performing logout");
        return clickLogout();
    }
    
    // Stats Verification
    public boolean areStatsDisplayed() {
        try {
            return isDisplayed(statsCard);
        } catch (Exception e) {
            return isDisplayed(driver.findElement(By.className("stats-card")));
        }
    }
}
