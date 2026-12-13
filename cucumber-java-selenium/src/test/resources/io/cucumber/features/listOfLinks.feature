Feature: Validate expected example links

  @ListOfExpectedLinks
  Scenario: User should be able to see expected list of links from the Homepage
    Given User is in Homepage of "https://the-internet.herokuapp.com/"
    Then User can validate availability of expected links