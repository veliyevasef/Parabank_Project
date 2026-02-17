Feature: Login

  Background:
    Given Navigate To Parabank
    And click Registration button
    And Fill required blanks
    When Click Register button on the Dialog content
    Then User should be registered successfully
    And Logout

  Scenario: Login
    Given Navigate To Parabank
    And Fill username and password
    When click Log in button
    Then User should be log in successfully