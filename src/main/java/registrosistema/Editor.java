package registrosistema;
import registrosistema.interfaces.Usuario;

import java.util.List;

public class Editor extends Usuario {
    private List<String> seccionesAsignadas;


    public Editor(int id, String nombre, String email, List<String> seccionesAsignadas) {
        super(id, nombre, email);
        this.seccionesAsignadas = seccionesAsignadas;
    }

}
