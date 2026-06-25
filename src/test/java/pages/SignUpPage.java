package pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.annotations.DefaultUrl;
import org.openqa.selenium.By;

@DefaultUrl("https://thinking-tester-contact-list.herokuapp.com/addUser")
public class SignUpPage extends PageObject {
    private final By firstName = By.id("firstName");
    private final By lastName  = By.id("lastName");
    private final By email     = By.id("email");
    private final By password  = By.id("password");
    private final By submit    = By.id("submit");

    public void registrar(String nombre, String apellido, String correo, String clave)
    {
        $(firstName).sendKeys(nombre);
        $(lastName).sendKeys(apellido);
        $(email).sendKeys(correo);
        $(password).sendKeys(clave);
        $(submit).click();
    }
}