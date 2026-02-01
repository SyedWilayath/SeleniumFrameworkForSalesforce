Feature: Authentication and Login
  The application should allow valid users to login and block invalid attempts.

  @smoke @ui
  Scenario: Valid user can login
    Given I am on the Salesforce login page
    When I login with valid credentials
    Then I should see the Home page

  @regression @ui
  Scenario: Invalid login shows error
    Given I am on the Salesforce login page
    When I attempt to login with invalid credentials
    Then I should see the login error message

  @security @ui
  Scenario: Expired password redirects to reset flow
    Given I am on the Salesforce login page
    When I login with an expired password
    Then I should be redirected to the password reset flow

  @mfa @ui
  Scenario: MFA flow triggers when enabled
    Given I am on the Salesforce login page
    When I login with a user that has MFA enabled
    Then I should be prompted for a second factor