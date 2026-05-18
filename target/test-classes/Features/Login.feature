Feature: This file contains login scenarios

Scenario Outline: User should be able to login valid username and password.
Given User is on login page
When User enters username "<Username>" and password "<Password>"
And User clicks on login button
Then User should on home screen

Examples:
|Username|Password|
|standard_user|secret_sauce|
|problem_user |secret_sauce|

