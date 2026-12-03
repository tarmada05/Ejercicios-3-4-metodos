import java.util.Scanner;

public class Ejercicio3 {

    public static void mostrarMenu() {
        System.out.println("Suma");
        System.out.println("Resta");
        System.out.println("Producto");
        System.out.println("División");
        System.out.println("Exponencial");
    }

    public static double sumar(double a, double b) {
        return a + b;
    }

    public static double restar(double a, double b) {
        return a - b;
    }

    public static double multiplicar(double a, double b) {
        return a * b;
    }

    public static double dividir(double a, double b) {
        return a / b;
    }

    public static double exponencial(double base, double exponente) {
        return Math.pow(base, exponente);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Introduce el primer valor: ");
        double a = input.nextDouble();

        System.out.print("Introduce el segundo valor: ");
        double b = input.nextDouble();

        int opcion;
        do {
            mostrarMenu();
            System.out.print("Escoge una opción (1-5): ");
            opcion = input.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Resultado:" + sumar(a, b));
                    break;
                case 2:
                    System.out.println("Resultado: " + restar(a, b));
                    break;
                case 3:
                    System.out.println("Resultado:" + multiplicar(a, b));
                    break;
                case 4:
                        System.out.println("Resultado:" + dividir(a, b));
                    break;
                case 5:
                    System.out.println("Resultado:" + exponencial(a, b));
                    break;
            }
        } while (opcion >= 1 && opcion <= 5);

    }
}
