package api;

import data.UsuarioNuevo;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import net.serenitybdd.rest.SerenityRest;

import java.util.Map;

public class UsuarioApiClient {
    private static final String BASE = "https://thinking-tester-contact-list.herokuapp.com";
    public Response crearUsuario(UsuarioNuevo usuario)
    {
        return SerenityRest
                .given()
                    .baseUri(BASE)
                    .contentType(ContentType.JSON)
                    .body(usuario)
                .when()
                    .post("/users");
    }
    public Response iniciarSesion(String email, String password) {
        return SerenityRest.given()
                .baseUri(BASE)
                .contentType(ContentType.JSON)
                .body(Map.of("email", email, "password", password))
                .when().post("/users/login");
    }
}
