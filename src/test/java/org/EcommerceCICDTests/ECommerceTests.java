package org.EcommerceCICDTests;

import org.EcommerceCICDPages.HomePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class ECommerceTests {

    WebDriver driver;
    HomePage homePage;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://demo.nopcommerce.com/");
        homePage = new HomePage(driver);
    }

    @Test
    public void testHomePageTitle() {
        String title = driver.getTitle();
        Assert.assertEquals(title, "nopCommerce demo store. Home page title");
    }

    @Test
    public void testSearchProduct() {
        homePage.search("laptop");
        Assert.assertTrue(driver.getPageSource().contains("laptop"));
    }

    @Test
    public void testInvalidSearch() {
        homePage.search("invalidproductname123");
        Assert.assertTrue(driver.getPageSource().contains("No products were found"));
    }

//    @Test(enabled=false)
//    public void testSelectProduct() {
//        homePage.search("laptop");
//        homePage.clickFirstProduct();
//        Assert.assertTrue(driver.getTitle().toLowerCase().contains("laptop"));
//    }

    @Test(enabled=false)
    public void testAddToCart() {
        homePage.search("laptop");
        homePage.clickFirstProduct();
        homePage.addToCart();
        Assert.assertTrue(driver.getPageSource().contains("The product has been added to your shopping cart"));
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
    
    //New Junior Branch Created.....!
}
