Feature: Login functionality
  Scenario: Successful Login without header
    Given user launches the browser
    When user opens login page
    And user enter the userid and password
      | beginner_Framework@gmail.com | 1234567890 |
    Then user see the welcome page with user name

  Scenario Outline: Verify different login credentials with more than 2 parameters
    Given user launches the browser
    When user opens login page
    And user enter "<userID>" and "<passwordID>"
    Then user see verify login fails "<message>"and successfully
    Examples:
      | userID                       | passwordID  | message                                                                                                              |
      | b@gmail.com                  | 1234567890  | Unknown email address. Check again or try your username.                                                             |
      | beginner_Framework@gmail.com | 12354658910 | Error: The password you entered for the email address beginner_Framework@gmail.com is incorrect. Lost your password? |
      | beginner_Framework@gmail.com | 1234567890  |                                                                                                                      |
