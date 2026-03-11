Feature: Create User
  Background:
    * url usersBaseUrl
    * call read('classpath:com/isa/api/common/headers.feature')

    @regression
    Scenario: create new user
      * def payload = call read('classpath:com/isa/api/helpers/data-generator.js')

      Given request payload
      When method post
      Then status 201
      And match response == read('classpath:com/isa/api/schemas/user-schema.json')