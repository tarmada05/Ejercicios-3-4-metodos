import java.util.Scanner;

public class Ejercicio4 {

    public static double calcula_bonificacion(double venta) {
        if (venta < 20000) {
            return 7000 + (venta * 0.02);
        } else if (venta <= 50000) {
            return 15000 + (venta * 0.03);
        } else {
            return 20000 + (venta * 0.12);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Introduce el precio de la venta");
        double venta = input.nextDouble();

        if (venta < 0) {
            System.out.println("La venta no puede ser negativa.");
        } else {
            double comision = calcula_bonificacion(venta);
            System.out.printlm("La comisión es ", comision);
        }
    }
}
