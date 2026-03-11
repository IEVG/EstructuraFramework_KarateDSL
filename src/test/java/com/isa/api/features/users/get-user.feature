Feature: Get user
  Background:
    * url usersBaseUrl
    * call read('classpath:com/isa/api/common/headers.feature')

    Scenario Outline: get user
      Given path <id>
      When method get
      Then status <status>
      Examples:
      | id  | status |
      | 1   | 200    |
      | 999 | 404    |