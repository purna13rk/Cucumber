Feature: Login
  1. User needs to Login
  2. User needs to login with values
  3. User needs to login using examples


  @LT1 @smoke @bug
  Scenario: User needs to login
    Given User on landing page
    When User enters username and password
    And User clicks on signin
    Then User in welcome page


  @LT2 @regression
  Scenario: User needs to login with values
    Given User on landing page
    When User enters "admin" and "Adm1n10"
    And User clicks on signin
    Then User in welcome page

  @LT3
  Scenario Outline: User needs to login using examples
    Given User on landing page
    When User enters "<username>" and "<password>"
    And User clicks on signin
    Then User in welcome page
    Examples:
      | username | password |
      | admin    | Adm1n10  |