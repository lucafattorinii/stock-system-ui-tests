package com.qa.stocksystem.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;


public class ProductsPage extends BasePage {
    
    // Page Elements
    @FindBy(id = "add-product-button")
    private WebElement addProductButton;
    
    @FindBy(id = "search-input")
    private WebElement searchInput;
    
    @FindBy(id = "filter-button")
    private WebElement filterButton;
    
    @FindBy(className = "product-card")
    private WebElement productCard;
    
    @FindBy(id = "products-table")
    private WebElement productsTable;
    
    @FindBy(id = "export-button")
    private WebElement exportButton;
    
    @FindBy(id = "low-stock-alert")
    private WebElement lowStockAlert;
    
    // Alternative locators
    private By addProductButtonBy = By.id("add-product-button");
    private By searchInputBy = By.id("search-input");
    private By productsTableBy = By.id("products-table");
    
    public ProductsPage(WebDriver driver) {
        super();
        PageFactory.initElements(driver, this);
    }
    
    // Page Actions
    public ProductsPage clickAddProduct() {
        System.out.println(info("Clicking add product button");
        try {
            click(addProductButton);
        } catch (Exception e) {
            click(driver.findElement(addProductButtonBy));
        }
        return this; // Return ProductsPage for now
    }
    
    public ProductsPage searchProduct(String productName) {
        System.out.println(info("Searching for product: {}", productName);
        try {
            type(searchInput, productName);
        } catch (Exception e) {
            type(driver.findElement(searchInputBy), productName);
        }
        waitForPageLoad();
        return this;
    }
    
    public ProductsPage clickFilter() {
        System.out.println(info("Clicking filter button");
        try {
            click(filterButton);
        } catch (Exception e) {
            click(driver.findElement(By.id("filter-button")));
        }
        return this;
    }
    
    public ProductsPage clickExport() {
        System.out.println(info("Clicking export button");
        try {
            click(exportButton);
        } catch (Exception e) {
            click(driver.findElement(By.id("export-button")));
        }
        return this;
    }
    
    public ProductsPage clickLowStockAlert() {
        System.out.println(info("Clicking low stock alert");
        try {
            click(lowStockAlert);
        } catch (Exception e) {
            click(driver.findElement(By.id("low-stock-alert")));
        }
        return this;
    }
    
    // Product Interaction
    public ProductsPage viewProduct(String productName) {
        System.out.println(info("Viewing product: {}", productName);
        WebElement productLink = driver.findElement(By.linkText(productName));
        click(productLink);
        return this; // Return ProductsPage for now
    }
    
    public ProductsPage editProduct(String productName) {
        System.out.println(info("Editing product: {}", productName);
        WebElement editButton = driver.findElement(By.xpath("//td[contains(text(),'" + productName + "')]/..//button[contains(text(),'Edit')]"));
        click(editButton);
        return this; // Return ProductsPage for now
    }
    
    public ProductsPage deleteProduct(String productName) {
        System.out.println(info("Deleting product: {}", productName);
        WebElement deleteButton = driver.findElement(By.xpath("//td[contains(text(),'" + productName + "')]/..//button[contains(text(),'Delete')]"));
        click(deleteButton);
        
        // Handle confirmation dialog
        WebElement confirmButton = driver.findElement(By.xpath("//button[contains(text(),'Confirm')]"));
        click(confirmButton);
        
        return this;
    }
    
    // Validation Methods
    public boolean isProductsTableDisplayed() {
        try {
            return isDisplayed(productsTable);
        } catch (Exception e) {
            return isDisplayed(driver.findElement(productsTableBy));
        }
    }
    
    public boolean isProductDisplayed(String productName) {
        try {
            return isDisplayed(driver.findElement(By.linkText(productName)));
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isAddProductButtonDisplayed() {
        try {
            return isDisplayed(addProductButton);
        } catch (Exception e) {
            return isDisplayed(driver.findElement(addProductButtonBy));
        }
    }
    
    public boolean isLowStockAlertDisplayed() {
        try {
            return isDisplayed(lowStockAlert);
        } catch (Exception e) {
            return isDisplayed(driver.findElement(By.id("low-stock-alert")));
        }
    }
    
    public int getProductCount() {
        try {
            return driver.findElements(By.className("product-card")).size();
        } catch (Exception e) {
            return 0;
        }
    }
    
    // Page Validation
    public ProductsPage verifyProductsPageLoaded() {
        System.out.println(info("Verifying products page is loaded");
        navigateTo(TestConfig.PRODUCTS_URL);
        
        // Check if key elements are present
        boolean tablePresent = isProductsTableDisplayed();
        boolean addButtonPresent = isAddProductButtonDisplayed();
        boolean searchPresent = isDisplayed(driver.findElement(searchInputBy));
        
        Assert.assertTrue(tablePresent, "Products table should be displayed");
        Assert.assertTrue(addButtonPresent, "Add product button should be displayed");
        Assert.assertTrue(searchPresent, "Search input should be displayed");
        
        return this;
    }
    
    public ProductsPage verifyProductExists(String productName) {
        System.out.println(info("Verifying product exists: {}", productName);
        Assert.assertTrue(isProductDisplayed(productName), 
            String.format("Product '%s' should be displayed", productName));
        return this;
    }
    
    public ProductsPage verifyProductDeleted(String productName) {
        System.out.println(info("Verifying product is deleted: {}", productName);
        Assert.assertFalse(isProductDisplayed(productName), 
            String.format("Product '%s' should not be displayed", productName));
        return this;
    }
    
    // Search Validation
    public ProductsPage verifySearchResults(String searchTerm) {
        System.out.println(info("Verifying search results for: {}", searchTerm);
        // Implementation would verify that search results contain the expected products
        return this;
    }
    
    // Bulk Operations
    public ProductsPage selectProducts(String... productNames) {
        System.out.println(info("Selecting products: {}", String.join(", ", productNames));
        for (String productName : productNames) {
            WebElement checkbox = driver.findElement(By.xpath("//td[contains(text(),'" + productName + "')]/..//input[@type='checkbox']"));
            click(checkbox);
        }
        return this;
    }
    
    public ProductsPage bulkDelete() {
        System.out.println(info("Performing bulk delete");
        WebElement bulkDeleteButton = driver.findElement(By.id("bulk-delete-button"));
        click(bulkDeleteButton);
        
        // Handle confirmation
        WebElement confirmButton = driver.findElement(By.xpath("//button[contains(text(),'Confirm')]"));
        click(confirmButton);
        
        return this;
    }
}
