package data;

public record ContactoNuevo (String firstName,String lastName,String email)
{
    public static ContactoNuevo valido()
    {
        return new ContactoNuevo("Jhojan","Cortes","jhojan" + System.currentTimeMillis()+"@test.com");
    }
}
