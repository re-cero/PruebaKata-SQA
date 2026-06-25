package data;

public record UsuarioNuevo(String firstName,String lastName,String email, String password)
{
    public static UsuarioNuevo aleatorio()
    {
        String email = "qa." + System.currentTimeMillis() + "@test.com";
        return new UsuarioNuevo("QA","Auto",email,"QAautopass1!");
    }
}
