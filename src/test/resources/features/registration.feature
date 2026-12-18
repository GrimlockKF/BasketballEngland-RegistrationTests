Feature: User registration
  As a new Basketball England member
  I want to register with valid details
  So that I can create an account

  Scenario: Successful registration
    Given I open the registration page
    When I fill in valid registration details
    And I submit the registration form
    Then I should see the account confirmation

  Scenario Outline: Registration with invalid details
    Given I open the registration page
    When I fill in valid registration details
    And I change the registration details to "<problem>"
    And I submit the registration form
    Then I should see the error for "<field>" with text "<message>"

    Examples:
      | problem             | field           | message                                                                   |
      | missing surname     | Surname         | Last Name is required                                                     |
      | different passwords | ConfirmPassword | Password did not match                                                    |
      | terms not accepted  | TermsAccept     | You must confirm that you have read and accepted our Terms and Conditions |
