Feature: Get photo by ID
  Background:
    * url photosBaseUrl
    * print 'photosBaseUrl:', photosBaseUrl
    * call read('classpath:com/isa/api/common/headers.feature')

    Scenario Outline: get photo by id
      Given path <id>
      When method get
      Then status <status>
      Examples:
        |id     |status  |
        |1      |200     |
        |999999 | 404    |