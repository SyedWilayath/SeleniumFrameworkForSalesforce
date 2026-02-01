package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;
import pages.LeadPage;
import utils.RestAssuredClient;

import java.util.HashMap;
import java.util.Map;

public class ApiSteps {
    private Response lastResponse;
    private final LeadPage leadPage = new LeadPage(factory.DriverFactory.getDriver());

    @Given("I create a Lead via API with payload:")
    public void iCreateALeadViaApi(io.cucumber.datatable.DataTable table) {
        Map<String, String> payload = new HashMap<>();
        table.asLists().forEach(row -> payload.put(row.get(0), row.get(1)));

        String baseApi = System.getProperty("api.base.url", "https://your-instance.salesforce.com/services/data/vXX.X");
        RestAssuredClient client = new RestAssuredClient(baseApi);

        // NOTE: For Salesforce, you need OAuth token; add Authorization header
        // accordingly
        Map<String, String> headers = new HashMap<>();
        headers.put("Authorization", "Bearer PLACEHOLDER_TOKEN");

        lastResponse = client.post("/sobjects/Lead/", payload, headers);
        Assertions.assertTrue(lastResponse.getStatusCode() == 201 || lastResponse.getStatusCode() == 200,
                "Expected lead created via API");
    }

    @When("I search for the Lead in the UI")
    public void iSearchForTheLeadInTheUi() {
        // Very basic flow: navigate to Leads tab and perform search; implement
        // according to your org
        DriverSearchHelper.openLeadsTab();
    }

    @Then("I should see the Lead with last name \"{string}\" in results")
    public void iShouldSeeTheLeadWithLastNameInResults(String lastName) {
        boolean found = DriverSearchHelper.searchLeadByLastName(lastName);
        Assertions.assertTrue(found, "Expected to find lead with last name: " + lastName);
    }
}

// Helper placeholder to keep steps concise. Implement search using your org
// locators.
class DriverSearchHelper {
    public static void openLeadsTab() {
        factory.DriverFactory.getDriver()
                .get(System.getProperty("base.url", "https://login.salesforce.com") + "/lightning/o/Lead/home");
    }

    public static boolean searchLeadByLastName(String lastName) {
        // Implement search and return true if found.
        return true; // placeholder
    }
}
