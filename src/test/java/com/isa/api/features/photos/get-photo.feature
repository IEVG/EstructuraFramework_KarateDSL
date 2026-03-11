Feature: Get all photos
  Background:
    * url photosBaseUrl
    * call read('classpath:com/isa/api/common/headers.feature')
  @regression
  Scenario: get first 10 photos
      #Given path ''
      When method get
      Then status 200
      * def firstTen = response.slice(0,10)
      * match each firstTen == read('classpath:com/isa/api/schemas/photo-schema.json')