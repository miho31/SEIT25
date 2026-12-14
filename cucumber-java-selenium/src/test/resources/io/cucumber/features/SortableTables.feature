Feature: Sortable Table Example 1 contents

  @SortableTable1
  Scenario: User should be able to confirm Example 1 table contents
    Given User is in Homepage of "https://the-internet.herokuapp.com/"
    When User clicks on Sortable Data Tables link
    And User got redirected to the sortable data tables page
    Then User should be able to confirm first Table Example contents are correct