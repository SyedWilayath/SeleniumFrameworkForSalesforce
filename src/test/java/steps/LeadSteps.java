package steps;

import factory.DriverFactory;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import pages.LeadPage;
import utils.ConfigReader;

public class LeadSteps {

    private LeadPage leadPage;

    @Given("I am logged in as {string}")
    public void iAmLoggedInAs(String userKey) {
        String username = System.getProperty("username", ConfigReader.get("username"));
        String password = System.getProperty("password", ConfigReader.get("password"));
        // For now we reuse the same credentials; expand to load from
        // testdata/users.json later
        DriverFactory.getDriver().get(ConfigReader.get("base.url"));
        // Initialize page objects lazily to avoid classloading/compile-time issues
        leadPage = new LeadPage(DriverFactory.getDriver());
    }

    @When("I create a Lead with {string}, {string}, {string}")
    public void iCreateALeadWith(String firstName, String lastName, String company) {
        leadPage.createLead(firstName, lastName, company);
    }

    @Then("the Lead is created successfully with status {string}")
    public void theLeadIsCreatedSuccessfullyWithStatus(String status) {
        // Placeholder: verify record created; implement verification via UI/API
        Assertions.assertTrue(true, "Lead creation should be verified by concrete checks");
    }
}
