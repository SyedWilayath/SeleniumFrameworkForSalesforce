package hooks;

import factory.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class TestHooks {

    @Before
    public void beforeScenario() {
        // Initialize driver per scenario using config
        String browser = System.getProperty("browser", "chrome");
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "true"));
        DriverFactory.initDriver(browser, headless);
    }

    @After
    public void afterScenario(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                // attach screenshot
                byte[] screenshot = ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.BYTES);
                Allure.addAttachment("screenshot", "image/png", new java.io.ByteArrayInputStream(screenshot), "png");
            }
        } catch (Exception e) {
            // ignore
        } finally {
            DriverFactory.quitDriver();
        }
    }
}
