Feature: Default headers
  Scenario: Headers
    * def tokenManager = callonce read('classpath:com/isa/api/auth/token-manager.feature')
    * def token = tokenManager.token
    * print 'token the tokenMaganer: ', token
    * def authHeader = 'Bearer ', token
    * configure headers = { Authorization: authHeader, 'Content-type': 'application/json' }