
@tag
Feature: Error Validation
  I want to use this template for my feature file

 
 Background:
Given I landed on Ecommerce Page
  
  
  @Errorvalidation
  Scenario Outline: Title of your scenario outline
    Given Logged in with username <name> and password <password>
    Then "Incorrect email or password." message is displayed
    
   Examples: 
      | name            | password    |
      | ish10@gmail.com | Selenium10 |
     