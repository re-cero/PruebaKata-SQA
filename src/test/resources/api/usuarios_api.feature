@api @smoke @usuarios

Feature: API de Usuarios
  Scenario: Registrar un nuevo usuario exitosamente
    When registro un usuario nuevo con datos validos
    Then la respuesta contiene el codigo 201
    And la respuesta incluye un token y el correo del usuario

  @contrato
  Scenario: La respuesta de registro cumple el contrato esperado
    When registro un usuario nuevo con datos validos
    Then la respuesta cumple el esquema "schemas/usuario.json"

  Scenario: Iniciar sesion por API con credenciales validas
    Given que tengo un usuario registrado
    When envío sus credenciales correctas al login
    Then la respuesta contiene el codigo 200
    And la respuesta incluye un token

  @negativo
  Scenario: Iniciar sesion por API con credenciales incorrectas
    Given que tengo un usuario registrado
    When envío una contraseña incorrecta al login
    Then la respuesta contiene el codigo 401

