package pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class ContactListPage extends PageObject {
    private final By addContactButton = By.id("add-contact");

    public boolean estaVisible()
    {
        return $(addContactButton).isVisible();
    }
    public void irACrearContacto()
    {
        $(By.id("add-contact")).click();
    }

    public boolean muestraContacto(String nombre)
    {
        return $(By.xpath("//td[contains(text(),'" + nombre + "')]")).isVisible();
    }

}
