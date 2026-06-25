package api;

import data.ContactoNuevo;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import net.serenitybdd.rest.SerenityRest;

public class ContactoApiClient {
    private static final String BASE = "https://thinking-tester-contact-list.herokuapp.com";
    public Response crearContacto(String token,ContactoNuevo contacto){
        return SerenityRest
                .given()
                    .baseUri(BASE)
                    .header("Authorization","Bearer "+token)
                    .contentType(ContentType.JSON)
                    .body(contacto)
                .when()
                    .post("/contacts");
    }
    public Response listarContactos(String token)
    {
        return SerenityRest
                .given()
                    .baseUri(BASE)
                    .header("Authorization","Bearer "+token)
                .when()
                    .get("/contacts");
    }
    public Response crearContactoSinToken(ContactoNuevo contacto)
    {
        return SerenityRest
                .given()
                    .baseUri(BASE)
                    .contentType(ContentType.JSON)
                    .body(contacto)
                .when()
                    .post("/contacts");
    }
    public Response obtenerContacto(String token, String id)
    {
        return SerenityRest.given()
                .baseUri(BASE)
                .header("Authorization", "Bearer " + token)
                .when().get("/contacts/" + id);
    }

    public Response actualizarContacto(String token, String id, ContactoNuevo contacto)
    {
        return SerenityRest.given()
                .baseUri(BASE)
                .header("Authorization", "Bearer " + token)
                .contentType(ContentType.JSON)
                .body(contacto)
                .when().put("/contacts/" + id);
    }

    public Response eliminarContacto(String token, String id)
    {
        return SerenityRest.given()
                .baseUri(BASE)
                .header("Authorization", "Bearer " + token)
                .when().delete("/contacts/" + id);
    }
    public Response crearContactoConBody(String token, Object body)
    {
        return SerenityRest.given()
                .baseUri(BASE)
                .header("Authorization", "Bearer " + token)
                .contentType(ContentType.JSON)
                .body(body)
                .when().post("/contacts");
    }
}
