Feature: Verifying omrbranch login module
scenario: Verifying omrbrancg login with valid cedentials

Given user is on the omrbranch page
When user enters username and password
And user click the login button
Then user should verify after login success message

