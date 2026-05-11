public class calculadora {
    private String marca;
    private String modelo;
    private boolean encendida;
    private double memoria;

    public calculadora(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
        this.encendida = false;
        this.memoria = 0;
    }

    public String encender() {
        encendida = true;
        return "Calculadora encendida";
    }

    public String apagar() {
        encendida = false;
        return "Calculadora apagada";
    }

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

    public String limpiar_memoria() {
        memoria = 0;
        return "Memoria limpiada";
    }

    public void guardarMemoria(double valor) {
        memoria = valor;
    }

    public String mostrarMemoria() {
        return "Memoria: " + memoria;
    }

    public boolean estaEncendida() {
        return encendida;
    }

    public double getMemoria() {
        return memoria;
    }

    public String mostrarModelo() {
        return "Modelo: " + modelo;
    }

    public String mostrarMarca() {
        return "Marca: " + marca;
    }
}