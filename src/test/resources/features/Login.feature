
Feature: Login functionality

  Scenario Outline: Verify login with multiple credentials

    Given user opens the application
    When user enters username "<username>"
    And user enters password "<password>"
    And user clicks on the Login button
    Then user should see "<expectedResult>"

    Examples:
      | username      | password     | expectedResult      |
      | standard_user | secret_sauce | Login successful    |
      | invalid_user  | wrong123     | Invalid credentials |
      | standard_user | wrong123     | Invalid credentials |
      | empty         | empty        | Required fields     |
