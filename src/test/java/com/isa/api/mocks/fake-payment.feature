Feature: Fake payment
  Scenario: pathMatches('/payment') && methodIs('post')
    * def responseStatus = 200
    * def response = { status: "APPROVED", transactionId: "12345" }

  Scenario: true
    * print request
    * def responseStatus = 404
    * def response = { error: "not matched" }