Feature:Login feature
@Smoke
Scenario:validate the username and password
Given user is on login page
When user enters valid username "harshitha@gmail.com"
When user enters valid password "h3377#"
And clicks on submit


@Regration
Scenario Outline: Validate the login functionality with valid username and password
Given user is on login page
When user enters valid username "<username>"
And user enters valid password "<password>"
And submit button
Examples:
|username|password
|testing@gmail.com|p2233$
|harshi@gmail.com|h4433#$