package com.qa.stocksystem.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class PurchaseOrdersPage extends BasePage {
    
    // Page Elements
    @FindBy(xpath = "//h1[contains(text(),'Purchase Orders') or contains(text(),'Órdenes de Compra')]")
    private WebElement pageHeader;
    
    @FindBy(id = "btn-add-order")
    private WebElement addOrderButton;
    
    @FindBy(id = "search-orders")
    private WebElement searchInput;
    
    @FindBy(id = "filter-status")
    private WebElement statusFilter;
    
    @FindBy(id = "filter-supplier")
    private WebElement supplierFilter;
    
    @FindBy(id = "btn-export")
    private WebElement exportButton;
    
    @FindBy(id = "orders-table")
    private WebElement ordersTable;
    
    @FindBy(css = "#orders-table tbody tr")
    private List<WebElement> orderRows;
    
    @FindBy(css = ".order-number")
    private List<WebElement> orderNumbers;
    
    @FindBy(css = ".order-status")
    private List<WebElement> orderStatuses;
    
    @FindBy(css = ".order-total")
    private List<WebElement> orderTotals;
    
    @FindBy(css = ".btn-view-order")
    private List<WebElement> viewButtons;
    
    @FindBy(css = ".btn-edit-order")
    private List<WebElement> editButtons;
    
    @FindBy(css = ".btn-delete-order")
    private List<WebElement> deleteButtons;
    
    @FindBy(css = ".pagination")
    private WebElement pagination;
    
    @FindBy(id = "no-orders-message")
    private WebElement noOrdersMessage;
    
    @FindBy(id = "loading-indicator")
    private WebElement loadingIndicator;
    
    @FindBy(css = ".alert-success")
    private WebElement successAlert;
    
    @FindBy(css = ".alert-error")
    private WebElement errorAlert;
    
    @FindBy(id = "bulk-actions")
    private WebElement bulkActions;
    
    @FindBy(css = ".checkbox-order")
    private List<WebElement> orderCheckboxes;
    
    @FindBy(id = "btn-bulk-delete")
    private WebElement bulkDeleteButton;
    
    @FindBy(id = "btn-bulk-status")
    private WebElement bulkStatusButton;
    
    public PurchaseOrdersPage() {
        PageFactory.initElements(driver, this);
    }
    
    // Page Verification
    public boolean isPageLoaded() {
        try {
            waitForElementVisible(pageHeader);
            return pageHeader.isDisplayed() && ordersTable.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public void verifyPageLoaded() {
        Assert.assertTrue(isPageLoaded(), "Purchase Orders page should be loaded");
        Assert.assertTrue(pageHeader.getText().contains("Purchase Orders") || 
                         pageHeader.getText().contains("Órdenes de Compra"),
                         "Page header should contain 'Purchase Orders' text");
    }
    
    // Search and Filter
    public void searchOrders(String searchTerm) {
        System.out.println("Searching orders with term: " + searchTerm);
        type(searchInput, searchTerm);
        waitForOrdersToLoad();
    }
    
    public void filterByStatus(String status) {
        System.out.println("Filtering orders by status: " + status);
        selectFromDropdown(statusFilter, status);
        waitForOrdersToLoad();
    }
    
    public void filterBySupplier(String supplier) {
        System.out.println("Filtering orders by supplier: " + supplier);
        selectFromDropdown(supplierFilter, supplier);
        waitForOrdersToLoad();
    }
    
    public void clearFilters() {
        System.out.println("Clearing all filters");
        searchInput.clear();
        selectFromDropdown(statusFilter, "All Statuses");
        selectFromDropdown(supplierFilter, "All Suppliers");
        waitForOrdersToLoad();
    }
    
    // Order Actions
    public void clickAddOrder() {
        System.out.println("Clicking Add Order button");
        click(addOrderButton);
    }
    
    public void viewOrder(int orderIndex) {
        System.out.println("Viewing order at index: " + orderIndex);
        if (orderIndex < viewButtons.size()) {
            click(viewButtons.get(orderIndex));
        } else {
            throw new IndexOutOfBoundsException("Order index out of bounds");
        }
    }
    
    public void editOrder(int orderIndex) {
        System.out.println("Editing order at index: " + orderIndex);
        if (orderIndex < editButtons.size()) {
            click(editButtons.get(orderIndex));
        } else {
            throw new IndexOutOfBoundsException("Order index out of bounds");
        }
    }
    
    public void deleteOrder(int orderIndex) {
        System.out.println("Deleting order at index: " + orderIndex);
        if (orderIndex < deleteButtons.size()) {
            click(deleteButtons.get(orderIndex));
            handleDeleteConfirmation();
        } else {
            throw new IndexOutOfBoundsException("Order index out of bounds");
        }
    }
    
    public void deleteOrder(String orderNumber) {
        System.out.println("Deleting order with number: " + orderNumber);
        int orderIndex = findOrderByNumber(orderNumber);
        if (orderIndex != -1) {
            deleteOrder(orderIndex);
        } else {
            throw new RuntimeException("Order not found: " + orderNumber);
        }
    }
    
    // Bulk Operations
    public void selectOrder(int orderIndex) {
        System.out.println("Selecting order at index: " + orderIndex);
        if (orderIndex < orderCheckboxes.size()) {
            click(orderCheckboxes.get(orderIndex));
        }
    }
    
    public void selectAllOrders() {
        System.out.println("Selecting all orders");
        for (WebElement checkbox : orderCheckboxes) {
            if (!checkbox.isSelected()) {
                click(checkbox);
            }
        }
    }
    
    public void bulkDeleteOrders() {
        System.out.println("Performing bulk delete");
        click(bulkDeleteButton);
        handleDeleteConfirmation();
    }
    
    public void bulkUpdateStatus(String newStatus) {
        System.out.println("Bulk updating status to: " + newStatus);
        click(bulkStatusButton);
        selectFromDropdown(By.id("bulk-status-select"), newStatus);
        click(By.id("btn-confirm-bulk-status"));
    }
    
    // Export
    public void exportOrders() {
        System.out.println("Exporting orders");
        click(exportButton);
        // Wait for export to complete (implementation depends on export mechanism)
        waitForElementNotVisible(loadingIndicator);
    }
    
    // Verification Methods
    public int getOrderCount() {
        waitForOrdersToLoad();
        return orderRows.size();
    }
    
    public boolean hasOrders() {
        return getOrderCount() > 0;
    }
    
    public boolean isEmptyStateDisplayed() {
        return isDisplayed(noOrdersMessage);
    }
    
    public String getOrderNumber(int orderIndex) {
        if (orderIndex < orderNumbers.size()) {
            return getText(orderNumbers.get(orderIndex));
        }
        return null;
    }
    
    public String getOrderStatus(int orderIndex) {
        if (orderIndex < orderStatuses.size()) {
            return getText(orderStatuses.get(orderIndex));
        }
        return null;
    }
    
    public String getOrderTotal(int orderIndex) {
        if (orderIndex < orderTotals.size()) {
            return getText(orderTotals.get(orderIndex));
        }
        return null;
    }
    
    public boolean isOrderPresent(String orderNumber) {
        return findOrderByNumber(orderNumber) != -1;
    }
    
    public boolean isSuccessMessageDisplayed() {
        return isDisplayed(successAlert);
    }
    
    public boolean isErrorMessageDisplayed() {
        return isDisplayed(errorAlert);
    }
    
    public String getSuccessMessage() {
        return getText(successAlert);
    }
    
    public String getErrorMessage() {
        return getText(errorAlert);
    }
    
    // Pagination
    public boolean hasNextPage() {
        WebElement nextButton = driver.findElement(By.cssSelector(".pagination .next"));
        return isDisplayed(nextButton) && nextButton.isEnabled();
    }
    
    public boolean hasPreviousPage() {
        WebElement prevButton = driver.findElement(By.cssSelector(".pagination .prev"));
        return isDisplayed(prevButton) && prevButton.isEnabled();
    }
    
    public void goToNextPage() {
        if (hasNextPage()) {
            WebElement nextButton = driver.findElement(By.cssSelector(".pagination .next"));
            click(nextButton);
            waitForOrdersToLoad();
        }
    }
    
    public void goToPreviousPage() {
        if (hasPreviousPage()) {
            WebElement prevButton = driver.findElement(By.cssSelector(".pagination .prev"));
            click(prevButton);
            waitForOrdersToLoad();
        }
    }
    
    // Helper Methods
    private void waitForOrdersToLoad() {
        waitForElementNotVisible(loadingIndicator);
        waitForElementVisible(ordersTable);
    }
    
    private int findOrderByNumber(String orderNumber) {
        for (int i = 0; i < orderNumbers.size(); i++) {
            if (orderNumbers.get(i).getText().equals(orderNumber)) {
                return i;
            }
        }
        return -1;
    }
    
    private void handleDeleteConfirmation() {
        try {
            WebElement confirmButton = driver.findElement(By.id("btn-confirm-delete"));
            waitForElementVisible(confirmButton);
            click(confirmButton);
            waitForElementNotVisible(confirmButton);
        } catch (Exception e) {
            // Confirmation dialog might not be present or might have different structure
            System.out.println("No confirmation dialog found or already handled");
        }
    }
    
    private void selectFromDropdown(WebElement dropdown, String option) {
        click(dropdown);
        WebElement optionElement = dropdown.findElement(By.xpath(".//option[text()='" + option + "']"));
        click(optionElement);
    }
    
    private void selectFromDropdown(By dropdownLocator, String option) {
        WebElement dropdown = driver.findElement(dropdownLocator);
        selectFromDropdown(dropdown, option);
    }
    
    private void waitForElementNotVisible(By locator) {
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
        } catch (Exception e) {
            // Element might already be invisible
        }
    }
    
    private void waitForElementNotVisible(WebElement element) {
        try {
            wait.until(ExpectedConditions.invisibilityOf(element));
        } catch (Exception e) {
            // Element might already be invisible
        }
    }
    
    // Test Data Methods
    public String getRandomOrderNumber() {
        if (hasOrders()) {
            int randomIndex = ThreadLocalRandom.current().nextInt(0, orderNumbers.size());
            return getOrderNumber(randomIndex);
        }
        return null;
    }
    
    public void verifyOrderData(String orderNumber, String expectedStatus, String expectedTotal) {
        int orderIndex = findOrderByNumber(orderNumber);
        Assert.assertNotEquals(orderIndex, -1, "Order should be found: " + orderNumber);
        
        String actualStatus = getOrderStatus(orderIndex);
        String actualTotal = getOrderTotal(orderIndex);
        
        Assert.assertEquals(actualStatus, expectedStatus, "Order status should match");
        Assert.assertEquals(actualTotal, expectedTotal, "Order total should match");
    }
    
    // Responsive Testing
    public void verifyResponsiveLayout() {
        // Test mobile view
        driver.manage().window().setSize(new org.openqa.selenium.Dimension(375, 667));
        waitForPageLoad();
        
        // Verify mobile-specific elements
        Assert.assertTrue(isDisplayed(searchInput), "Search should be visible on mobile");
        Assert.assertTrue(isDisplayed(ordersTable), "Orders table should adapt to mobile");
        
        // Test tablet view
        driver.manage().window().setSize(new org.openqa.selenium.Dimension(768, 1024));
        waitForPageLoad();
        
        // Verify tablet layout
        Assert.assertTrue(isDisplayed(bulkActions), "Bulk actions should be visible on tablet");
        
        // Test desktop view
        driver.manage().window().setSize(new org.openqa.selenium.Dimension(1920, 1080));
        waitForPageLoad();
    }
    
    // Performance Testing
    public void measurePageLoadTime() {
        long startTime = System.currentTimeMillis();
        navigateTo(getCurrentUrl());
        verifyPageLoaded();
        long endTime = System.currentTimeMillis();
        
        long loadTime = endTime - startTime;
        System.out.println("Purchase Orders page load time: " + loadTime + "ms");
        
        Assert.assertTrue(loadTime < 3000, "Page should load within 3 seconds");
    }
    
    // Accessibility Testing
    public void verifyAccessibility() {
        // Check for proper ARIA labels
        WebElement searchLabel = driver.findElement(By.cssSelector("label[for='search-orders']"));
        Assert.assertTrue(isDisplayed(searchLabel), "Search input should have a label");
        
        // Check for keyboard navigation
        searchInput.sendKeys(Keys.TAB);
        WebElement focusedElement = driver.switchTo().activeElement();
        Assert.assertTrue(focusedElement.equals(statusFilter) || focusedElement.equals(supplierFilter),
                         "Should be able to navigate with keyboard");
    }
}
