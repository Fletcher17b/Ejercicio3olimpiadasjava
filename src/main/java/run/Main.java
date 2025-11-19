package run;


import registrosistema.Administrador;

public class Main {
    public static void main(String[] args) {
        GestorUsuarios gestor = new GestorUsuarios();
        Administrador administrador = new Administrador(1, "Juan Perez", "juan@gmail.com", 5);
        Administrador administrador2 = new Administrador(2, "Fatima Zogaib", "fatima@gmail.com", 1);
        Administrador administrador3 = new Administrador(3, "Andres Castillo", "andres@gmail.com", 2);

        gestor.guardarUsuario(1, administrador);

    }

}
