package registrosistema.interfaces;

/*
       clase abstracta que Administrador, Editor y Lector extenderan
 */
public abstract class Usuario {
    int id;
    String nombre;
    String email;

    public Usuario(int id, String nombre, String email)
    {
    }
}
