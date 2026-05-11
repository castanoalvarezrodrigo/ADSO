import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        calculadora calc = new calculadora("Casio", "FX-82");

        System.out.println(calc.encender());

        System.out.print("Ingrese la operación (+, -, *, /): ");
        String operacion = scanner.nextLine();

        System.out.print("Ingrese primer número: ");
        double a = Double.parseDouble(scanner.nextLine());
        System.out.print("Ingrese segundo número: ");
        double b = Double.parseDouble(scanner.nextLine());

        double resultado = 0;
        try {
            switch (operacion) {
                case "+":
                    resultado = calc.sumar(a, b);
                    System.out.println("Resultado de la suma: " + resultado);
                    break;
                case "-":
                    resultado = calc.restar(a, b);
                    System.out.println("Resultado de la resta: " + resultado);
                    break;
                case "*":
                    resultado = calc.multiplicar(a, b);
                    System.out.println("Resultado de la multiplicación: " + resultado);
                    break;
                case "/":
                    resultado = calc.dividir(a, b);
                    System.out.println("Resultado de la división: " + resultado);
                    break;
                default:
                    System.out.println("Operación no válida.");
            }
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }

        scanner.close();
    }
}