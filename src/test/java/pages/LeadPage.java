package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LeadPage {
    private final WebDriver driver;

    private final By newButton = By.cssSelector("button[title='New']");
    private final By firstName = By.cssSelector("input[name='firstName']");
    private final By lastName = By.cssSelector("input[name='lastName']");
    private final By company = By.cssSelector("input[name='company']");
    private final By saveButton = By.cssSelector("button[title='Save']");

    public LeadPage(WebDriver driver) {
        this.driver = driver;
    }

    public void createLead(String fName, String lName, String comp) {
        driver.findElement(newButton).click();
        driver.findElement(firstName).sendKeys(fName);
        driver.findElement(lastName).sendKeys(lName);
        driver.findElement(company).sendKeys(comp);
        driver.findElement(saveButton).click();
    }
}
