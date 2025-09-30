package org.EcommerceCICDPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage extends BasePage {

    private By productLink = By.cssSelector(".product_img_link");
    private By addToCartButton = By.name("Submit");
    private By proceedToCheckout = By.cssSelector(".button-container a[title='Proceed to checkout']");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public void selectFirstProduct() {
        driver.findElement(productLink).click();
    }

    public void addToCart() {
        driver.findElement(addToCartButton).click();
    }

    public boolean isProceedToCheckoutVisible() {
        return driver.findElement(proceedToCheckout).isDisplayed();
    }
}
