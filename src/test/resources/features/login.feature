@smoke @ui @login
Feature: Inicio de sesion por UI

  Scenario: Login Exitoso
    Given que existe un nuevo usuario
    When inicio sesion con sus credenciales
    Then veo la lista de contactos

  @negativo
  Scenario: Login con contrasena incorrecta muestra error
    Given que existe un nuevo usuario
    When intento iniciar sesion con una contrasena incorrecta
    Then veo un mensaje de error de credenciales