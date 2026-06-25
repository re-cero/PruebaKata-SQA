package pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.annotations.DefaultUrl;
import org.openqa.selenium.By;


@DefaultUrl("https://thinking-tester-contact-list.herokuapp.com/")
public class LoginPage extends PageObject {
    private final By errorMessage = By.id("error");
    private final By emailField = By.id("email");
    private final By passwordField = By.id("password");
    private final By submitButom = By.id("submit");

    public void login (String email,String password)
    {
        $(emailField).sendKeys(email);
        $(passwordField).sendKeys(password);
        $(submitButom).click();
    }
    public void openPage()
    {
        openAt("https://thinking-tester-contact-list.herokuapp.com/");
    }

    public String mensajeError() {
        return $(errorMessage).getText();
    }
}
