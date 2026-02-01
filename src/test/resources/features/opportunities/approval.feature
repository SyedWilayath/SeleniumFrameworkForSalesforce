Feature: Opportunity Approval
  Verify approval process for opportunities.

  @workflow @ui
  Scenario: Submit opportunity for approval and approve
    Given I am logged in as "sales_manager"
    And an Opportunity exists with name "AutoApproval Test"
    When I submit the Opportunity for approval
    Then the Opportunity should be in "Pending Approval" status
    When a user with approver role approves the Opportunity
    Then the Opportunity status should be "Approved"