Feature: Manage Users in OrangeHRM

  Scenario Outline: Add and Delete a User successfully
    Given user navigates to url "<url>"
    When user enters username "<userName>" and password "<Password>"
    And user clicks on the login button
    And user clicks on the Admin tab
    And user gets the number of records found
    And user clicks on the Add button
    And user fills required data with: role "<userRole>", employee "<employeeName>", username "<newUserName>", status "<status>", password "<userPassword>", confirm password "<confirmPass>"
    And user clicks on the Save button
    Then the number of records should increase by 1
    When user searches for user with username "<newUserName>", role "<userRole>", employee "<employeeName>", and status "<status>"
    And user deletes the user
    And user clicks on the Admin tab
    Then the number of records should decrease by 1

    Examples:
      | url | userName | Password | userRole | employeeName     | newUserName   | status  | userPassword | confirmPass  |
      | url | username | password | ESS      | Sagar hag hgfkag | EslamHassan123 | Enabled | Password123@ | Password123@ |

  Scenario Outline: Add and Delete a User successfully
    Given user navigates to url "<url>"
    When user enters username "<userName>" and password "<Password>"
    And user navigates to u
    And user clicks on the Admin tab
    And user gets the number of records found
    And user clicks on the Add button
    And user fills required data with: role "<userRole>", employee "<employeeName>", username "<newUserName>", status "<status>", password "<userPassword>", confirm password "<confirmPass>"
    And user clicks on the Save button
    Then the number of records should increase by 1
    When user searches for user with username "<newUserName>", role "<userRole>", employee "<employeeName>", and status "<status>"
    And user deletes the user
    And user clicks on the Admin tab
    Then the number of records should decrease by 1

    Examples:
      | url | userName | Password | userRole | employeeName     | newUserName   | status  | userPassword | confirmPass  |
      | url | username | password | ESS      | Sagar hag hgfkag | EslamHassan123 | Enabled | Password123@ | Password123@ |