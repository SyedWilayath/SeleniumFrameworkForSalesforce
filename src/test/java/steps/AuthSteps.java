package steps;

import org.junit.jupiter.api.Assertions;

import factory.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import utils.ConfigReader;

public class AuthSteps {

    private LoginPage loginPage;

    @Given("I am on the Salesforce login page")
    public void iAmOnTheSalesforceLoginPage() {
        String baseUrl = System.getProperty("base.url", ConfigReader.get("base.url"));
        loginPage = new LoginPage(DriverFactory.getDriver());
        loginPage.open(baseUrl);
    }

    @When("I login with valid credentials")
    public void iLoginWithValidCredentials() {
        String username = System.getProperty("username", ConfigReader.get("username"));
        String password = System.getProperty("password", ConfigReader.get("password"));
        loginPage.login(username, password);
    }

    @Then("I should see the Home page")
    public void iShouldSeeTheHomePage() {
        Assertions.assertTrue(loginPage.isHomePageDisplayed(), "Home page not reached");
    }

    @When("I attempt to login with invalid credentials")
    public void iAttemptToLoginWithInvalidCredentials() {
        loginPage.login("invalid@example.com", "badPass");
    }

    @Then("I should see the login error message")
    public void iShouldSeeTheLoginErrorMessage() {
        String err = loginPage.getLoginErrorMessage();
        Assertions.assertTrue(err != null && !err.isEmpty(), "Expected an error message on failed login");
    }
}
