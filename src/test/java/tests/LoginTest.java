package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import pages.LoginPage;
import pages.MenuPage;
import pages.ProductsPage;

public class LoginTest {

    public WebDriver driver;
    LoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        loginPage = new LoginPage(driver);
    }

    @Test
    public void validLoginTest() {

        // Login
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();

        // Verify Products page
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"),
                "Login failed: Inventory page not loaded");

        ProductsPage productsPage = new ProductsPage(driver);
        Assert.assertTrue(productsPage.isProductsPageDisplayed(),
                "Products page not displayed after login");

        // Add to cart
        productsPage.addFirstProductToCart();
        Assert.assertEquals(productsPage.getCartCount(), "1",
                "Item not added to cart");

        // Logout
        MenuPage menu = new MenuPage(driver);
        menu.logout();

        Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo"),
                "Logout failed");
    }

    @Test
    public void invalidLoginTest() {

        loginPage.enterUsername("wrong_user");
        loginPage.enterPassword("wrong_pass");
        loginPage.clickLogin();

        String errorMsg = loginPage.getErrorMessage();
        Assert.assertTrue(errorMsg.contains("Username and password"),
                "Error message not displayed for invalid login");
    }

        @AfterMethod
        public void tearDown() throws InterruptedException {
            Thread.sleep(5000); 
            driver.quit();
        }

}
