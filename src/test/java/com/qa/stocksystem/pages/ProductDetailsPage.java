package com.qa.stocksystem.pages;

import com.qa.stocksystem.config.TestConfig;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;


public class ProductDetailsPage extends BasePage {
    
    // Page Elements
    @FindBy(className = "product-title")
    private WebElement productTitle;
    
    @FindBy(className = "product-description")
    private WebElement productDescription;
    
    @FindBy(className = "product-price")
    private WebElement productPrice;
    
    @FindBy(className = "product-stock")
    private WebElement productStock;
    
    @FindBy(className = "product-sku")
    private WebElement productSku;
    
    @FindBy(id = "edit-product-button")
    private WebElement editProductButton;
    
    @FindBy(id = "delete-product-button")
    private WebElement deleteProductButton;
    
    @FindBy(id = "back-to-products")
    private WebElement backToProductsButton;
    
    @FindBy(className = "product-status")
    private WebElement productStatus;
    
    // Alternative locators
    private By productTitleBy = By.className("product-title");
    private By editProductButtonBy = By.id("edit-product-button");
    private By deleteProductButtonBy = By.id("delete-product-button");
    
    public ProductDetailsPage(WebDriver driver) {
        super();
        PageFactory.initElements(driver, this);
    }
    
    // Page Actions
    public ProductsPage clickBackToProducts() {
        System.out.println(info("Clicking back to products");
        try {
            click(backToProductsButton);
        } catch (Exception e) {
            click(driver.findElement(By.id("back-to-products")));
        }
        return new ProductsPage(driver);
    }
    
    public ProductsPage clickEditProduct() {
        System.out.println(info("Clicking edit product button");
        try {
            click(editProductButton);
        } catch (Exception e) {
            click(driver.findElement(editProductButtonBy));
        }
        return new ProductsPage(driver); // Return ProductsPage for now
    }
    
    public ProductDetailsPage clickDeleteProduct() {
        System.out.println(info("Clicking delete product button");
        try {
            click(deleteProductButton);
        } catch (Exception e) {
            click(driver.findElement(deleteProductButtonBy));
        }
        
        // Handle confirmation dialog
        WebElement confirmButton = driver.findElement(By.xpath("//button[contains(text(),'Confirm')]"));
        click(confirmButton);
        
        return this;
    }
    
    // Product Information
    public String getProductTitle() {
        try {
            return getText(productTitle);
        } catch (Exception e) {
            return getText(driver.findElement(productTitleBy));
        }
    }
    
    public String getProductDescription() {
        return getText(productDescription);
    }
    
    public String getProductPrice() {
        return getText(productPrice);
    }
    
    public int getProductStock() {
        String stockText = getText(productStock);
        // Extract numeric value from stock text
        return Integer.parseInt(stockText.replaceAll("[^0-9]", ""));
    }
    
    public String getProductSku() {
        return getText(productSku);
    }
    
    public String getProductStatus() {
        return getText(productStatus);
    }
    
    // Validation Methods
    public ProductDetailsPage verifyProductDetailsLoaded(String productName) {
        System.out.println(info("Verifying product details page loaded for: {}", productName);
        
        // Verify product title contains product name
        String title = getProductTitle();
        Assert.assertTrue(title.contains(productName), 
            String.format("Product title should contain product name '%s'", productName));
        
        // Verify key elements are present
        Assert.assertTrue(isDisplayed(productDescription), "Product description should be displayed");
        Assert.assertTrue(isDisplayed(productPrice), "Product price should be displayed");
        Assert.assertTrue(isDisplayed(productStock), "Product stock should be displayed");
        Assert.assertTrue(isDisplayed(productSku), "Product SKU should be displayed");
        
        return this;
    }
    
    public ProductDetailsPage verifyProductPrice(String expectedPrice) {
        System.out.println(info("Verifying product price: {}", expectedPrice);
        String actualPrice = getProductPrice();
        Assert.assertTrue(actualPrice.contains(expectedPrice), 
            String.format("Product price should contain '%s'", expectedPrice));
        return this;
    }
    
    public ProductDetailsPage verifyProductStock(int expectedStock) {
        System.out.println(info("Verifying product stock: {}", expectedStock);
        int actualStock = getProductStock();
        Assert.assertEquals(actualStock, expectedStock, 
            String.format("Product stock should be '%d'", expectedStock));
        return this;
    }
    
    public ProductDetailsPage verifyProductStatus(String expectedStatus) {
        System.out.println(info("Verifying product status: {}", expectedStatus);
        String actualStatus = getProductStatus();
        Assert.assertTrue(actualStatus.contains(expectedStatus), 
            String.format("Product status should contain '%s'", expectedStatus));
        return this;
    }
    
    // Edit/Delete Operations
    public ProductDetailsPage verifyEditButtonDisplayed() {
        Assert.assertTrue(isDisplayed(editProductButton), 
            "Edit button should be displayed");
        return this;
    }
    
    public ProductDetailsPage verifyDeleteButtonDisplayed() {
        Assert.assertTrue(isDisplayed(deleteProductButton), 
            "Delete button should be displayed");
        return this;
    }
    
    public ProductsPage verifyProductDeleted() {
        // Verify we're back on products page after deletion
        Assert.assertEquals(getCurrentUrl(), TestConfig.PRODUCTS_URL, 
            "Should be redirected to products page after deletion");
        return new ProductsPage(driver);
    }
    
    // Stock Management
    public ProductDetailsPage updateStock(int newStock) {
        System.out.println(info("Updating product stock to: {}", newStock);
        
        // This would involve finding stock input field and updating it
        // Implementation depends on the actual UI design
        WebElement stockInput = driver.findElement(By.id("stock-input"));
        type(stockInput, String.valueOf(newStock));
        
        // Save changes
        WebElement saveButton = driver.findElement(By.id("save-button"));
        click(saveButton);
        
        // Wait for update to complete
        waitForPageLoad();
        
        return this;
    }
    
    // Image/Attachment Management
    public ProductDetailsPage uploadProductImage(String imagePath) {
        System.out.println(info("Uploading product image: {}", imagePath);
        
        // This would involve finding file input and uploading image
        WebElement fileInput = driver.findElement(By.id("product-image-input"));
        fileInput.sendKeys(imagePath);
        
        // Wait for upload to complete
        waitForPageLoad();
        
        return this;
    }
    
    // Comments/Notes
    public ProductDetailsPage addComment(String comment) {
        System.out.println(info("Adding comment: {}", comment);
        
        // This would involve finding comment input and adding comment
        WebElement commentInput = driver.findElement(By.id("comment-input"));
        type(commentInput, comment);
        
        // Submit comment
        WebElement submitButton = driver.findElement(By.id("submit-comment"));
        click(submitButton);
        
        return this;
    }
    
    // History/Audit Trail
    public ProductDetailsPage viewProductHistory() {
        System.out.println(info("Viewing product history");
        
        // This would click on history tab or button
        WebElement historyButton = driver.findElement(By.id("history-button"));
        click(historyButton);
        
        return this;
    }
    
    // Related Products
    public ProductsPage viewRelatedProducts() {
        System.out.println(info("Viewing related products");
        
        // This would click on related products section
        WebElement relatedProductsLink = driver.findElement(By.id("related-products"));
        click(relatedProductsLink);
        
        return new ProductsPage(driver);
    }
}
