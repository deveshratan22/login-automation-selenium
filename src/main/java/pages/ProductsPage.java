package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage {

    WebDriver driver;

    By productsTitle = By.className("title");
    By addToCartBtn = By.id("add-to-cart-sauce-labs-backpack");
    By cartBadge = By.className("shopping_cart_badge");

public void addFirstProductToCart() {
    driver.findElement(addToCartBtn).click();
}

public String getCartCount() {
    return driver.findElement(cartBadge).getText();
}


    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isProductsPageDisplayed() {
        return driver.findElement(productsTitle)
                     .getText()
                     .equalsIgnoreCase("Products");
    }
}
