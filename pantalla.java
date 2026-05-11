import java.util.Scanner;

public class pantalla {
    private String contenido;

    public pantalla() {
        contenido = "";
    }

    public String mostrarTexto(String texto) {
        contenido = texto;
        System.out.println(contenido);
        return contenido;
    }

    public String limpiarPantalla() {
        contenido = "";
        return "Pantalla limpia";
    }
}