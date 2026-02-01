Feature: Leads CRUD
  Create, edit and delete leads from Salesforce UI.

  @regression @ui
  Scenario Outline: Create lead with valid data
    Given I am logged in as "<user>"
    When I create a Lead with "<firstName>", "<lastName>", "<company>"
    Then the Lead is created successfully with status "<status>"

    Examples:
      | user       | firstName | lastName | company     | status |
      | sales_user | John      | Doe      | Acme Corp   | Open   |
      | sales_user | Test      | Lead     | Example Ltd | Open   |