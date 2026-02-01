package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OpportunityPage {
    private final WebDriver driver;

    private final By newButton = By.cssSelector("button[title='New']");
    private final By nameField = By.cssSelector("input[name='Name']");
    private final By saveButton = By.cssSelector("button[title='Save']");
    private final By submitForApproval = By.xpath("//button[contains(.,'Submit for Approval')]");

    public OpportunityPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openOpportunitiesTab() {
        driver.get(System.getProperty("base.url", "https://login.salesforce.com") + "/lightning/o/Opportunity/home");
    }

    public void createOpportunity(String name) {
        driver.findElement(newButton).click();
        driver.findElement(nameField).sendKeys(name);
        driver.findElement(saveButton).click();
    }

    public void submitForApproval() {
        driver.findElement(submitForApproval).click();
    }
}
