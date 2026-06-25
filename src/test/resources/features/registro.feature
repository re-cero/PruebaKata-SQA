@ui @signup
Feature: Registro de usuario por UI

  @smoke
  Scenario: Registro exitoso desde la interfaz
    Given que estoy en la pagina de registro
    When me registro con datos validos
    Then veo la lista de contactos