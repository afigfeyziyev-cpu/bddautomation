@registr
Feature: Registration

  Background: Precondition
    Given the user is on the Facebook Home page
    When the user click the create new account btn

  @smoke
  Scenario Outline: User leaves "<case>" fields blank
    And the user leaves the "<firstname>" and "<lastname>" fields empty
    And selects birthdate as "<date>"
    And selects gender as "<gender>"
    And enters "<email>" in the mobile number or email field
    And enters "<password>" in the new password field
    And clicks the "Sign Up" button
    Then the user should see an error message saying "<errormsj>"
    Examples:
      | case                   | firstname | lastname | date        | gender | email             | password  | errormsj                                                                            |
      | firstnmae and lastname |           |          | Jun 30 1997 | Male   | elmxlyv@gmail.com | test@1234 | What’s your name?                                                                   |
      | lastname               | ELmdar    |          | Jun 30 1997 | Male   | elmxlyv@gmail.com | test@1234 | What’s your name?                                                                   |
      | firstname              |           | ALiyev   | Jun 30 1997 | Male   | elmxlyv@gmail.com | test@1234 | What’s your name?                                                                   |
      | invalid date           | ELmdar    | ALiyev   | Jun 30 2025 | Male   | elmxlyv@gmail.com | test@1234 | It looks like you entered the wrong info. Please be sure to use your real birthday. |
      | email                  | ELmdar    | ALiyev   | Jun 30 1997 | Female |                   | test@1234 | You'll use this when you log in and if you ever need to reset your password.        |
      | gender                 | ELmdar    | ALiyev   | Jun 30 1997 |        | elmxlyv@gmail.com | test@1234 | Please choose a gender. You can change who can see this later.                      |
