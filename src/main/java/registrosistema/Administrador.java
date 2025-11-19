package registrosistema;

import registrosistema.interfaces.Usuario;

public class Administrador extends Usuario {

    // este es el agregado
    private int nivelDeAcceso;

    public Administrador(int id, String nombre, String email, int nivelDeAcceso) {
        super(id, nombre, email);
        this.nivelDeAcceso = nivelDeAcceso;
    }





}
