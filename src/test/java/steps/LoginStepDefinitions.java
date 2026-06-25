package steps;

import api.UsuarioApiClient;
import data.UsuarioNuevo;
import io.cucumber.java.en.*;
import pages.LoginPage;
import pages.ContactListPage;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginStepDefinitions {

    LoginPage loginPage;
    ContactListPage contactListPage;
    UsuarioApiClient usuarioApi = new UsuarioApiClient();
    UsuarioNuevo usuario;

    @Given ("que existe un nuevo usuario")
    public void queExisteUnNuevoUsuarioRegistrado()
    {
        // Creado mediante API
        usuario = UsuarioNuevo.aleatorio();
        usuarioApi.crearUsuario(usuario).then().statusCode(201);

    }

    @When ("inicio sesion con sus credenciales")
    public void inicioSesionConSusCredenciales()
    {
        loginPage.openPage();
        loginPage.login(usuario.email(), usuario.password());
    }

    @Given ("estoy en la pagina de login")
    public void estoyEnLaPaginaDeLogin()
    {
        loginPage.openPage();
    }

    @When("ingreso el email {string} y la contrasena {string}")
    public void ingresoCrendenciales(String email, String password)
    {
        // Creado anteriormente desde la interfaz de forma manual
        loginPage.login(email,password);
    }
    @Then("veo la lista de contactos")
    public void veoListaDeContactos()
    {
        assertThat(contactListPage.estaVisible()).isTrue();
    }

    @When("intento iniciar sesion con una contrasena incorrecta")
    public void intentoLoginPasswordIncorrecta()
    {
        loginPage.openPage();
        loginPage.login(usuario.email(), "ClaveIncorrecta123");
    }

    @Then("veo un mensaje de error de credenciales")
    public void veoMensajeDeError()
    {
        assertThat(loginPage.mensajeError()).containsIgnoringCase("Incorrect username or password");
    }

}
