Feature: Basic Authentication Log in

  @BasicAuth
  Scenario: User should be able to log in to browser's Basic Authentication
    Given User is in Homepage of "https://the-internet.herokuapp.com/"
    When User clicks on Link Text "Basic Auth"
    And username and password are supplemented through the URL
    Then User will be redirected to the congratulatory message page