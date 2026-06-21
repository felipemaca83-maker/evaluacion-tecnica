Feature: User Lifecycle Management

  Background:
    * url api.urlBase
    * header Content-Type = 'application/json'

  Scenario: Full Flow for User
    # 1. Post
    * def usuarioGenerado = Java.type('utils.DataGenerator').generarUsuario()
    Given path api.createUser
    And request usuarioGenerado
    When method post
    Then status 200

    # 2. Get
    Given path api.createUser + "/" + usuarioGenerado.username
    When method get
    Then status 200
    And match response.username == usuarioGenerado.username

    # 3. Put
    * def nuevosDatos = Java.type('utils.DataGenerator').generarUsuario()
    Given path api.createUser + "/" + usuarioGenerado.username
    And request nuevosDatos
    When method put
    Then status 200

    # 5. Delete
    Given path api.createUser + "/" + usuarioGenerado.username
    When method delete
    Then status 200