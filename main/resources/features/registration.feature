Feature: User Registration

Scenario: Register new user

Given user is on registration page
When user enters registration details
| firstName | Shubhi |
| lastName | Sharma |
| email | Shubhi123@test.com |
| password | Password123 |
Then registration should be successful