package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

public class LoginPage {
    private final WebDriver driver;

    private final By usernameField = By.id("username");
    private final By passwordField = By.id("password");
    private final By loginButton = By.id("Login");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open(String url) {
        driver.get(url);
    }

    public void login(String username, String password) {
        driver.findElement(usernameField).clear();
        driver.findElement(usernameField).sendKeys(username);
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(loginButton).click();
    }

    public String getLoginErrorMessage() {
        WebElement err = driver.findElement(By.cssSelector("#error"));
        return err.getText();
    }

    public boolean isHomePageDisplayed() {
        try {
            // Lightning global header or nav bar are good indicators of a logged-in home
            // page
            boolean header = WaitUtils.waitFor(driver,
                    d -> d.findElements(By.cssSelector("div.slds-global-header")).size() > 0, 10);
            if (header)
                return true;
        } catch (Exception ignored) {
        }
        try {
            boolean nav = driver.findElements(By.cssSelector("one-app-nav-bar")).size() > 0;
            if (nav)
                return true;
        } catch (Exception ignored) {
        }
        String title = driver.getTitle().toLowerCase();
        String url = driver.getCurrentUrl().toLowerCase();
        return title.contains("home") || url.contains("home");
    }
}
