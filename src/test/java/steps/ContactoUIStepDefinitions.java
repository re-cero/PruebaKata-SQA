package steps;

import io.cucumber.java.en.*;
import pages.ContactListPage;
import pages.AddContactPage;

import static org.assertj.core.api.Assertions.assertThat;

public class ContactoUIStepDefinitions {
    ContactListPage contactListPage;
    AddContactPage addContactPage;

    @When("agrego un nuevo contacto con sus datos")
    public void agregoUnNuevoContacto()
    {
        contactListPage.irACrearContacto();
        addContactPage.agregarContacto("Jhojan", "Cortes", "jhojan@test.com");
    }

    @Then("el contacto aparece en la lista")
    public void elContactoApareceEnLaLista()
    {
        assertThat(contactListPage.muestraContacto("Jhojan")).isTrue();
    }
}