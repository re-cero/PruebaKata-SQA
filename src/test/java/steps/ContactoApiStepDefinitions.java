package steps;

import io.cucumber.java.en.*;
import io.restassured.response.Response;
import api.UsuarioApiClient;
import api.ContactoApiClient;
import data.UsuarioNuevo;
import data.ContactoNuevo;

import java.util.Map;

import static org.hamcrest.Matchers.*;

public class ContactoApiStepDefinitions {
    UsuarioApiClient usuarioApi = new UsuarioApiClient();
    ContactoApiClient contactoApi = new ContactoApiClient();

    String token;
    Response respuesta;
    String contactoId;

    @Given ("que tengo un usuario autenticado")
    public void queTengoUsuarioAutenticado()
    {
       UsuarioNuevo usuario = UsuarioNuevo.aleatorio();
       Response signup = usuarioApi.crearUsuario(usuario);
       signup.then().statusCode(201);
       token = signup.jsonPath().getString("token");
    }
    @When("creo un contacto con datos validos")
    public void creoUnContacto()
    {
        respuesta = contactoApi.crearContacto(token,ContactoNuevo.valido());
    }
    @Then("el contacto se crea con codigo {int}")
    public void elContactoSeCreaConCodigo(int codigo)
    {
        respuesta.then().statusCode(codigo);
    }
    @And("la respuesta incluye el id del contacto")
    public void laRespuestaIncluyeId()
    {
        respuesta.then().body("_id",notNullValue());
    }
    @And("que tengo un contacto creado")
    public void queTengoUnContactoCreado()
    {
        Response creado = contactoApi.crearContacto(token, ContactoNuevo.valido());
        creado.then().statusCode(201);
        contactoId = creado.jsonPath().getString("_id");
    }

    @When("consulto mi lista de contactos")
    public void consultoMiListaDeContactos()
    {
        respuesta = contactoApi.listarContactos(token);
    }

    @Then("la lista responde con código {int}")
    public void laListaRespondeConCodigo(int codigo)
    {
        respuesta.then().statusCode(codigo);
    }

    @And("la lista contiene al menos un contacto")
    public void laListaContieneAlMenosUnContacto()
    {
        respuesta.then().body("size()", greaterThan(0));
    }

    @When("intento crear un contacto sin estar autenticado")
    public void intentoCrearContactoSinAuth()
    {
        respuesta = contactoApi.crearContactoSinToken(ContactoNuevo.valido());
    }

    @Then("la petición es rechazada con código {int}")
    public void laPeticionEsRechazadaConCodigo(int codigo)
    {
        respuesta.then().statusCode(codigo);
    }

    @When("consulto ese contacto por su id")
    public void consultoEseContactoPorSuId()
    {
        respuesta = contactoApi.obtenerContacto(token, contactoId);
    }

    @When("actualizo ese contacto")
    public void actualizoEseContacto()
    {
        respuesta = contactoApi.actualizarContacto(token, contactoId, ContactoNuevo.valido());
    }

    @When("elimino ese contacto")
    public void eliminoEseContacto()
    {
        respuesta = contactoApi.eliminarContacto(token, contactoId);
    }

    @Then("el contacto responde con código {int}")
    public void elContactoRespondeConCodigo(int codigo)
    {
        respuesta.then().statusCode(codigo);
    }

    @And("al consultarlo de nuevo responde con código {int}")
    public void alConsultarloDeNuevoRespondeConCodigo(int codigo)
    {
        contactoApi.obtenerContacto(token, contactoId).then().statusCode(codigo);
    }

    @When("intento crear un contacto sin el nombre")
    public void intentoCrearContactoSinNombre()
    {
        respuesta = contactoApi.crearContactoConBody(token, Map.of("lastName", "Cortes"));
    }
    @When("intento crear un contacto con la fecha de nacimiento {string}")
    public void intentoCrearContactoConFecha(String birthdate)
    {
        respuesta = contactoApi.crearContactoConBody(token,
                Map.of("firstName", "Test", "lastName", "Fecha", "birthdate", birthdate));
    }

}
