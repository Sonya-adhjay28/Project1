Feature: SauceDemo Login

Scenario: User should be able to login with valid credentials
  Given User is on login page
  When User enters valid email and valid password
  When User click on sign in
  Then User should be logged in successfully

Scenario: User should not be able to login with invalid password
  Given User is on login page
  When User enters valid email and invalid password
  When User click on sign in
  Then User should see error message "Epic sadface: Username and password do not match any user in this service"

Scenario: User should not be able to login with invalid username
  Given User is on login page
  When User enters invalid email and valid password
  When User click on sign in
  Then User should see error message "Epic sadface: Username and password do not match any user in this service"

Scenario: User should not be able to login with both invalid credentials
  Given User is on login page
  When User enters invalid email and invalid password
  When User click on sign in
  Then User should see error message "Epic sadface: Username and password do not match any user in this service"

Scenario: User should not be able to login with empty username
  Given User is on login page
  When User enters empty email and valid password
  When User click on sign in
  Then User should see error message "Epic sadface: Username is required"

Scenario: User should not be able to login with empty password
  Given User is on login page
  When User enters valid email and empty password
  When User click on sign in
  Then User should see error message "Epic sadface: Password is required"

Scenario: Locked out user should not be able to login
  Given User is on login page
  When User enters locked user and valid password
  When User click on sign in
  Then User should see error message "Epic sadface: Sorry, this user has been locked out."

Scenario: Problem user should login successfully
  Given User is on login page
  When User enters problem user and valid password
  When User click on sign in
  Then User should be logged in successfully

Scenario: Performance glitch user should login successfully
  Given User is on login page
  When User enters performance glitch user and valid password
  When User click on sign in
  Then User should be logged in successfully

Scenario: Visual user should login successfully
  Given User is on login page
  When User enters visual user and valid password
  When User click on sign in
  Then User should be logged in successfully