Feature: Login Feature

  As a user, I want to login app so that I can view my profile

  Scenario: Successful login with valid credentials
    Given the user is on the login page
    When the user enters a valid username and password
    And the user submits the login form
    Then the user should be redirected to the home page