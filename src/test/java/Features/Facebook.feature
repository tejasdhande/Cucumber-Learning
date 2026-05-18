Feature: Facebook tests.

@smoke @login
Scenario: Login with invalid email and password
Given User enters invalid email and password
And User clicks on the login button
Then Error message is displayed

@regression @password
Scenario: Forgotten password? link open page to change password
Given user clicks on Forgotten password link
Then Forgot password page is displayed
