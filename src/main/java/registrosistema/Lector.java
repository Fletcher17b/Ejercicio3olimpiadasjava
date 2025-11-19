package registrosistema;

import registrosistema.interfaces.Usuario;

import java.util.Set;

public class Lector extends Usuario {
    // implica que no se repiten los temas.
    private Set<String> temasFavoritos;

    public Lector(int id, String nombre, String email, Set<String> temasFavoritos) {
        super(id, nombre, email);
        this.temasFavoritos = temasFavoritos;
    }
}
