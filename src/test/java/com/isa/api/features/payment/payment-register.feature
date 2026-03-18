Feature: Payment

  @regression
  Scenario: Regiter payment with mock
    Given url 'http://localhost:8097/payment'
    And request { "amount": 5000 }
    When method post
    Then status 200
    And match response.status == "APPROVED"
