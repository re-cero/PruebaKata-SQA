package steps;

import api.UsuarioApiClient;
import io.cucumber.java.en.*;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import net.serenitybdd.rest.SerenityRest;
import data.UsuarioNuevo;
import static org.hamcrest.Matchers.notNullValue;
import static org.hamcrest.Matchers.equalTo;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class UsuarioApiStepDefinitions {
    private  UsuarioNuevo usuario;
    private Response respuesta;
    UsuarioApiClient usuarioApi = new UsuarioApiClient();

    @When("registro un usuario nuevo con datos validos")
    public void registroUnNuevoUsuario()
    {
        usuario = UsuarioNuevo.aleatorio();
        respuesta = usuarioApi.crearUsuario(usuario);

    }
    @Then("la respuesta contiene el codigo {int}")
    public void laRespeustaTieneCodigo(int codigo)
    {
        respuesta.then().statusCode(codigo);
    }
    @And("la respuesta incluye un token y el correo del usuario")
    public void laRespustaIncluyeTokenYCorreo()
    {
        respuesta.then()
                .body("token",notNullValue())
                .body("user.email",equalTo(usuario.email()));
    }
    @Then("la respuesta cumple el esquema {string}")
    public void laRespuestaCumpleElEsquema(String esquema)
    {
        respuesta.then().body(matchesJsonSchemaInClasspath(esquema));
    }
    @Given("que tengo un usuario registrado")
    public void queTengoUnUsuarioRegistrado() {
        usuario = UsuarioNuevo.aleatorio();
        usuarioApi.crearUsuario(usuario).then().statusCode(201);
    }

    @When("envío sus credenciales correctas al login")
    public void envioCredencialesCorrectas() {
        respuesta = usuarioApi.iniciarSesion(usuario.email(), usuario.password());
    }

    @When("envío una contraseña incorrecta al login")
    public void envioPasswordIncorrecta() {
        respuesta = usuarioApi.iniciarSesion(usuario.email(), "ClaveIncorrecta123");
    }

    @And("la respuesta incluye un token")
    public void laRespuestaIncluyeUnToken() {
        respuesta.then().body("token", notNullValue());
    }

}
