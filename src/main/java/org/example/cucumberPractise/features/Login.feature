Feature: Login functionality

  @Smoke
  Scenario Outline: Check login functionality

    Given user is on login page
    When user enters valid "<UserName>" and "<Password>"
    Then user closes the browser
    Examples:
      | UserName | Password |
      | Admin    | admin123 |

  @Smoke
    Scenario Outline: Capture screenshot

    Given user is on login page
    When user enters valid "<UserName>" and "<Password>"
    Then user captures screenshot

    Examples:
      | UserName | Password |
      | Admin    | admin123 |

  @Testing
  Scenario: Dropdown Automation Redbus application
    Given user launches Redbus application
    When user enters from and to destination details
    And selects date
    Then user is able to see bus listing details