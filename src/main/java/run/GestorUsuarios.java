package run;

import registrosistema.interfaces.Usuario;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class GestorUsuarios {
    public static void guardarUsuario(int id, Usuario usuario) {
        Map<Integer, Usuario> usuariosGuardados = new HashMap<>();
        usuariosGuardados.put(id, usuario);
    }

    /*
        ordenar usuarios alfabeticamente
     */
    public HashMap<String, Integer>obtenerNombresUsuariosAlfabetico() {
        return null;
    }

    /*
        obtener reporte de usuarios por tipo de usuario (Administrador, Editor, Lector)
     */
    public Set<String> obtenerReporteUsuarios() {
        return null;
    }
}
