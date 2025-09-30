package org.EcommerceCICDPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void search(String query) {
        WebElement searchBox = driver.findElement(By.id("small-searchterms"));
        searchBox.clear();
        searchBox.sendKeys(query);
        driver.findElement(By.cssSelector("form[action='/search'] button[type='submit']")).click();
    }

    public void clickFirstProduct() {
        driver.findElement(By.cssSelector(".product-item")).click();
    }

    public void addToCart() {
        driver.findElement(By.id("add-to-cart-button-4")).click(); // Product ID may change per product
    }
}
