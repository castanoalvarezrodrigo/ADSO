public class operaciones {

    public double sumar(double a, double b) {
        return a + b;
    }

    public double restar(double a, double b) {
        return a - b;
    }

    public double multiplicar(double a, double b) {
        return a * b;
    }

    public double dividir(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("No se puede dividir por cero");
        }
        return a / b;
    }

    public String mostrarResultado(double resultado) {
        return "Resultado: " + resultado;
    }

    public String encender() {
        return "Operaciones listas";
    }

    public String apagar() {
        return "Operaciones apagadas";
    }

    public String limpiar_memoria() {
        return "Memoria de operaciones limpiada";
    }
}