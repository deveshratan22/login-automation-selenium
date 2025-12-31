package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MenuPage {

    WebDriver driver;
    WebDriverWait wait;

    By menuBtn = By.id("react-burger-menu-btn");
    By logoutLink = By.id("logout_sidebar_link");

    public MenuPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public void logout() {

        // Wait & click menu
        wait.until(ExpectedConditions.elementToBeClickable(menuBtn)).click();

        // Wait & click logout
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink)).click();
    }
}
