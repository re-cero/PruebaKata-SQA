@ui @contactos
Feature: Gestion de contactos por UI

  Background:
    Given que existe un nuevo usuario
    And inicio sesion con sus credenciales

  @smoke
  Scenario: Crear un contacto desde la interfaz
    When agrego un nuevo contacto con sus datos
    Then el contacto aparece en la lista