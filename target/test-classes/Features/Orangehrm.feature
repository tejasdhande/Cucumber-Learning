Feature: OrangeHRM Home Page scenarios

Background:
Given User is on login page of orange hrm application
When user enters valid username "Admin" and password "admin123"
And user clicks on login button
Then Home Page should be displayed

Scenario: Search button should be displayed on leave page
When User clicks on leave button
Then seach button should be displayed
And search buttton should be enabled

#Scenario: logout link should be displayed
#When user clicks on user image
#Then logout link should be displayed
