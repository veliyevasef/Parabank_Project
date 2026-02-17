Feature: Request loan

  Background:
    Given Navigate To Parabank
    And User Register and Login with Autohelper

  Scenario: Request loan
      And Click Request loan button on the Left nav
      And Type loan ammount
      And Type Down amount
      Then Click Apply now button
      And User loan should be approved
