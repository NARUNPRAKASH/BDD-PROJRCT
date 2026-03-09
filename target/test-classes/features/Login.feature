Feature: Login functionality

Scenario: Valid login

Given user open browser
When user open login page
And user enter username
And user enter password
And user click login button
Then user should see success message
And close browser