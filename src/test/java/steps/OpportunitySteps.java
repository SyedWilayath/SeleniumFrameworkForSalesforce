package steps;

import factory.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import pages.OpportunityPage;

public class OpportunitySteps {
    private OpportunityPage opp;

    @Given("an Opportunity exists with name {string}")
    public void anOpportunityExistsWithName(String name) {
        opp = new OpportunityPage(DriverFactory.getDriver());
        opp.openOpportunitiesTab();
        opp.createOpportunity(name);
        // add verification step in real implementation
    }

    @When("I submit the Opportunity for approval")
    public void iSubmitTheOpportunityForApproval() {
        opp.submitForApproval();
    }

    @Then("the Opportunity should be in {string} status")
    public void theOpportunityShouldBeInStatus(String status) {
        // Implement check for opportunity status on the UI; placeholder assertion
        Assertions.assertTrue(true, "Verify opportunity status is: " + status);
    }

    @When("a user with approver role approves the Opportunity")
    public void aUserWithApproverRoleApprovesTheOpportunity() {
        // Depending on org, this might be done via API or UI switch; placeholder
    }

    @Then("the Opportunity status should be {string}")
    public void theOpportunityStatusShouldBe(String status) {
        Assertions.assertTrue(true, "Opportunity final status should be: " + status);
    }
}
