package pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class AddContactPage extends PageObject {
    private final By firstName = By.id("firstName");
    private final By lastName  = By.id("lastName");
    private final By email     = By.id("email");
    private final By submit    = By.id("submit");

    public void agregarContacto(String nombre, String apellido, String correo) {
        $(firstName).sendKeys(nombre);
        $(lastName).sendKeys(apellido);
        $(email).sendKeys(correo);
        $(submit).click();
    }
}