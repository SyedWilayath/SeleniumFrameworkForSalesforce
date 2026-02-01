Feature: Create Lead via API and verify in UI

  @api @ui
  Scenario: Create lead via REST API and verify visible in UI
    Given I create a Lead via API with payload:
      | firstName | Jane |
      | lastName  | APITest |
      | company   | API Co. |
    When I search for the Lead in the UI
    Then I should see the Lead with last name "APITest" in results
