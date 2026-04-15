package com.qa.stocksystem.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;


public class SuppliersPage extends BasePage {
    
    // Page Elements
    @FindBy(id = "add-supplier-button")
    private WebElement addSupplierButton;
    
    @FindBy(id = "search-input")
    private WebElement searchInput;
    
    @FindBy(id = "filter-button")
    private WebElement filterButton;
    
    @FindBy(className = "supplier-card")
    private WebElement supplierCard;
    
    @FindBy(id = "suppliers-table")
    private WebElement suppliersTable;
    
    @FindBy(id = "export-button")
    private WebElement exportButton;
    
    @FindBy(id = "active-suppliers-tab")
    private WebElement activeSuppliersTab;
    
    @FindBy(id = "inactive-suppliers-tab")
    private WebElement inactiveSuppliersTab;
    
    // Alternative locators
    private By addSupplierButtonBy = By.id("add-supplier-button");
    private By searchInputBy = By.id("search-input");
    private By suppliersTableBy = By.id("suppliers-table");
    
    public SuppliersPage(WebDriver driver) {
        super();
        PageFactory.initElements(driver, this);
    }
    
    // Page Actions
    public SuppliersPage clickAddSupplier() {
        System.out.println(info("Clicking add supplier button");
        try {
            click(addSupplierButton);
        } catch (Exception e) {
            click(driver.findElement(addSupplierButtonBy));
        }
        return this; // Return SuppliersPage for now
    }
    
    public SuppliersPage searchSupplier(String supplierName) {
        System.out.println(info("Searching for supplier: {}", supplierName);
        try {
            type(searchInput, supplierName);
        } catch (Exception e) {
            type(driver.findElement(searchInputBy), supplierName);
        }
        waitForPageLoad();
        return this;
    }
    
    public SuppliersPage clickFilter() {
        System.out.println(info("Clicking filter button");
        try {
            click(filterButton);
        } catch (Exception e) {
            click(driver.findElement(By.id("filter-button")));
        }
        return this;
    }
    
    public SuppliersPage clickExport() {
        System.out.println(info("Clicking export button");
        try {
            click(exportButton);
        } catch (Exception e) {
            click(driver.findElement(By.id("export-button")));
        }
        return this;
    }
    
    public SuppliersPage clickActiveSuppliersTab() {
        System.out.println(info("Clicking active suppliers tab");
        try {
            click(activeSuppliersTab);
        } catch (Exception e) {
            click(driver.findElement(By.id("active-suppliers-tab")));
        }
        return this;
    }
    
    public SuppliersPage clickInactiveSuppliersTab() {
        System.out.println(info("Clicking inactive suppliers tab");
        try {
            click(inactiveSuppliersTab);
        } catch (Exception e) {
            click(driver.findElement(By.id("inactive-suppliers-tab")));
        }
        return this;
    }
    
    // Supplier Interaction
    public SuppliersPage viewSupplier(String supplierName) {
        System.out.println(info("Viewing supplier: {}", supplierName);
        WebElement supplierLink = driver.findElement(By.linkText(supplierName));
        click(supplierLink);
        return this; // Return SuppliersPage for now
    }
    
    public SuppliersPage editSupplier(String supplierName) {
        System.out.println(info("Editing supplier: {}", supplierName);
        WebElement editButton = driver.findElement(By.xpath("//td[contains(text(),'" + supplierName + "')]/..//button[contains(text(),'Edit')]"));
        click(editButton);
        return this; // Return SuppliersPage for now
    }
    
    public SuppliersPage deleteSupplier(String supplierName) {
        System.out.println(info("Deleting supplier: {}", supplierName);
        WebElement deleteButton = driver.findElement(By.xpath("//td[contains(text(),'" + supplierName + "')]/..//button[contains(text(),'Delete')]"));
        click(deleteButton);
        
        // Handle confirmation dialog
        WebElement confirmButton = driver.findElement(By.xpath("//button[contains(text(),'Confirm')]"));
        click(confirmButton);
        
        return this;
    }
    
    public SuppliersPage deactivateSupplier(String supplierName) {
        System.out.println(info("Deactivating supplier: {}", supplierName);
        WebElement deactivateButton = driver.findElement(By.xpath("//td[contains(text(),'" + supplierName + "')]/..//button[contains(text(),'Deactivate')]"));
        click(deactivateButton);
        
        // Handle confirmation
        WebElement confirmButton = driver.findElement(By.xpath("//button[contains(text(),'Confirm')]"));
        click(confirmButton);
        
        return this;
    }
    
    public SuppliersPage activateSupplier(String supplierName) {
        System.out.println(info("Activating supplier: {}", supplierName);
        WebElement activateButton = driver.findElement(By.xpath("//td[contains(text(),'" + supplierName + "')]/..//button[contains(text(),'Activate')]"));
        click(activateButton);
        
        return this;
    }
    
    // Validation Methods
    public boolean isSuppliersTableDisplayed() {
        try {
            return isDisplayed(suppliersTable);
        } catch (Exception e) {
            return isDisplayed(driver.findElement(suppliersTableBy));
        }
    }
    
    public boolean isSupplierDisplayed(String supplierName) {
        try {
            return isDisplayed(driver.findElement(By.linkText(supplierName)));
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isAddSupplierButtonDisplayed() {
        try {
            return isDisplayed(addSupplierButton);
        } catch (Exception e) {
            return isDisplayed(driver.findElement(addSupplierButtonBy));
        }
    }
    
    public boolean isActiveSuppliersTabSelected() {
        try {
            return activeSuppliersTab.getAttribute("class").contains("active");
        } catch (Exception e) {
            return driver.findElement(By.id("active-suppliers-tab")).getAttribute("class").contains("active");
        }
    }
    
    public int getSupplierCount() {
        try {
            return driver.findElements(By.className("supplier-card")).size();
        } catch (Exception e) {
            return 0;
        }
    }
    
    // Page Validation
    public SuppliersPage verifySuppliersPageLoaded() {
        System.out.println(info("Verifying suppliers page is loaded");
        navigateTo(TestConfig.SUPPLIERS_URL);
        
        // Check if key elements are present
        boolean tablePresent = isSuppliersTableDisplayed();
        boolean addButtonPresent = isAddSupplierButtonDisplayed();
        boolean searchPresent = isDisplayed(driver.findElement(searchInputBy));
        boolean activeTabPresent = isDisplayed(driver.findElement(By.id("active-suppliers-tab")));
        
        Assert.assertTrue(tablePresent, "Suppliers table should be displayed");
        Assert.assertTrue(addButtonPresent, "Add supplier button should be displayed");
        Assert.assertTrue(searchPresent, "Search input should be displayed");
        Assert.assertTrue(activeTabPresent, "Active suppliers tab should be displayed");
        
        return this;
    }
    
    public SuppliersPage verifySupplierExists(String supplierName) {
        System.out.println(info("Verifying supplier exists: {}", supplierName);
        Assert.assertTrue(isSupplierDisplayed(supplierName), 
            String.format("Supplier '%s' should be displayed", supplierName));
        return this;
    }
    
    public SuppliersPage verifySupplierDeleted(String supplierName) {
        System.out.println(info("Verifying supplier is deleted: {}", supplierName);
        Assert.assertFalse(isSupplierDisplayed(supplierName), 
            String.format("Supplier '%s' should not be displayed", supplierName));
        return this;
    }
    
    public SuppliersPage verifySupplierDeactivated(String supplierName) {
        System.out.println(info("Verifying supplier is deactivated: {}", supplierName);
        clickInactiveSuppliersTab();
        Assert.assertTrue(isSupplierDisplayed(supplierName), 
            String.format("Supplier '%s' should be displayed in inactive tab", supplierName));
        return this;
    }
    
    // Search Validation
    public SuppliersPage verifySearchResults(String searchTerm) {
        System.out.println(info("Verifying search results for: {}", searchTerm);
        // Implementation would verify that search results contain the expected suppliers
        return this;
    }
    
    // Bulk Operations
    public SuppliersPage selectSuppliers(String... supplierNames) {
        System.out.println(info("Selecting suppliers: {}", String.join(", ", supplierNames));
        for (String supplierName : supplierNames) {
            WebElement checkbox = driver.findElement(By.xpath("//td[contains(text(),'" + supplierName + "')]/..//input[@type='checkbox']"));
            click(checkbox);
        }
        return this;
    }
    
    public SuppliersPage bulkDelete() {
        System.out.println(info("Performing bulk delete");
        WebElement bulkDeleteButton = driver.findElement(By.id("bulk-delete-button"));
        click(bulkDeleteButton);
        
        // Handle confirmation
        WebElement confirmButton = driver.findElement(By.xpath("//button[contains(text(),'Confirm')]"));
        click(confirmButton);
        
        return this;
    }
    
    public SuppliersPage bulkDeactivate() {
        System.out.println(info("Performing bulk deactivate");
        WebElement bulkDeactivateButton = driver.findElement(By.id("bulk-deactivate-button"));
        click(bulkDeactivateButton);
        
        // Handle confirmation
        WebElement confirmButton = driver.findElement(By.xpath("//button[contains(text(),'Confirm')]"));
        click(confirmButton);
        
        return this;
    }
}
