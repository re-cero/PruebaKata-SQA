package steps;

import io.cucumber.java.en.*;
import pages.SignUpPage;
import data.UsuarioNuevo;

public class UsuarioUiStepDefinitions {
    SignUpPage signupPage;

    @Given("que estoy en la pagina de registro")
    public void queEstoyEnLaPaginaDeRegistro()
    {
        signupPage.open();
    }

    @When("me registro con datos validos")
    public void meRegistroConDatosValidos()
    {
        UsuarioNuevo u = UsuarioNuevo.aleatorio();
        signupPage.registrar(u.firstName(), u.lastName(), u.email(), u.password());
    }
}