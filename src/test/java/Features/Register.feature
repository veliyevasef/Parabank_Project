Feature: Register Parabank Functionality

  Background:
  Given Navigate To Parabank

  Scenario: User Registration
    And click Registration button
    And Fill required blanks
    When Click Register button on the Dialog content
    Then User should be registered successfully
    And Logout

