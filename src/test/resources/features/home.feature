Feature: Home Page
  Scenario: Verify Home Page with login
    Given user launches the browser
    When user opens login page
    And user enter the userid and password
      | beginner_Framework@gmail.com | 1234567890 |
    And user opens home page
    Then verify all text in Home Page

  Scenario: Verify Home Page without login
    Given user launches the browser
    When user opens login page
    And user opens home page
    Then verify all text in Home Page

