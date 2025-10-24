

Feature: Explore Hotel Module
@login
  Scenario Outline: Search hotels with all fields
    Given User is on the OMR Branch hotel page
    When User enter "<userName>" and "<password>" and click login
    Then User should verify success message after login "Welcome Rameena"
    When User search hotel "<state>","<city>","<roomType>","<checkIn>","<check-out>","<No of Room>","<No of Adults>" and "<No of Childs>"
    Then User should verify after search hotel success message "Select Hotel"

    Examples: 
      | userName | password | state | city | roomType | checkIn | check-out | No of Room | No of Adults | No of Childs |
      | rameeharshu30@gmail.com | Rameena@2015 | Tamil Nadu | Chennai | Luxury | 2025-05-07 | 2025-05-10 |1-One | 2-Two |  2 |

  Scenario Outline: Search hotels with mandatory fields
    Given User is on the OMR Branch hotel page
    When User enter "<userName>" and "<password>" and click login
    Then User should verify success message after login "Welcome Rameena"
    When User search hotel "<state>","<city>","<checkIn>","<check-out>","<No of Room>" and "<No of Adults>"
    Then User should verify after search hotel success message "Select Hotel"

    Examples: 
      | userName | password | state | city | checkIn | check-out | No of Room | No of Adults |
      | rameeharshu30@gmail.com | Rameena@2015 | Tamil Nadu | Chennai | 2025-05-07 | 2025-05-10 | 1-One | 2-Two |

  Scenario Outline: Search hotels without entering any fields
    Given User is on the OMR Branch hotel page
    When User enter "<userName>" and "<password>" and click login
    Then User should verify success message after login "Welcome Rameena"
    And User click Search button
    Then User should verify after search hotel error message "Please select state", "Please select city", "Please select Check-in date", "Please select Check-out date", "Please select no. of rooms" and "Please select no. of adults"

    Examples: 
      | userName | password |
      | rameeharshu30@gmail.com | Rameena@2015 |
