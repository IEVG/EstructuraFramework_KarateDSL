Feature: Fake payment
  Scenario: POST /payment
    * def response = { status: "APPROVED", transactionId: "12345" }