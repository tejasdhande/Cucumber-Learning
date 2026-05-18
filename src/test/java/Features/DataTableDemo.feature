Feature: This file contains login scenarios

Scenario: User should be able to login valid username and password.
Given user enables feature flag
|featureFlagName|featureFlagValue|
|loginFlag|on|
|homeFlag|on|

Given User is on login page
When User enters username "standard_user" and password "secret_sauce"
And User clicks on login button
Then User should on home screen