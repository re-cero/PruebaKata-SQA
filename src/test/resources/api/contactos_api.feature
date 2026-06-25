@api @contactos
Feature: API de Contactos
  Scenario: Crear un contacto con un usuario autenticado
    Given que tengo un usuario autenticado
    When creo un contacto con datos validos
    Then el contacto se crea con codigo 201
    And la respuesta incluye el id del contacto

  Scenario: Listar los contactos de un usuario autenticado
    Given que tengo un usuario autenticado
    And que tengo un contacto creado
    When consulto mi lista de contactos
    Then la lista responde con código 200
    And la lista contiene al menos un contacto

  @negativo
  Scenario: Crear un contacto sin autenticacion es rechazado
    When intento crear un contacto sin estar autenticado
    Then la petición es rechazada con código 401

  Scenario: Consultar un contacto por su id
    Given que tengo un usuario autenticado
    And que tengo un contacto creado
    When consulto ese contacto por su id
    Then el contacto responde con código 200

  Scenario: Actualizar contacto existente
    Given que tengo un usuario autenticado
    And que tengo un contacto creado
    When actualizo ese contacto
    Then el contacto responde con código 200

  @smoke
  Scenario: Eliminar un contacto y verificar que ya no existe
    Given que tengo un usuario autenticado
    And que tengo un contacto creado
    When elimino ese contacto
    Then el contacto responde con código 200
    And al consultarlo de nuevo responde con código 404

  @negativo
  Scenario: Crear un contacto sin el nombre es rechazado
    Given que tengo un usuario autenticado
    When intento crear un contacto sin el nombre
    Then la petición es rechazada con código 400

  @bug
  Scenario Outline: Crear un contacto con fecha de nacimiento invalida
    Given que tengo un usuario autenticado
    When intento crear un contacto con la fecha de nacimiento "<date>"
    Then la petición es rechazada con código 400
  Examples:
  |date        |
  | 2090-01-01 |
  | 1000-01-01 |
  | 0001-01-01 |