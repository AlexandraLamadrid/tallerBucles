import java.util.Scanner;

public class CajaRegistradora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double total = 0;
        int opcion;

        do {
            System.out.println("\nMenú:");
            System.out.println("1. Hamburguesa $50");
            System.out.println("2. Papas $30");
            System.out.println("3. Refresco $20");
            System.out.println("4. Salir");
            System.out.print("Elija una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> total += 50;
                case 2 -> total += 30;
                case 3 -> total += 20;
                case 4 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 4);

        System.out.println("Total a pagar: $" + total);
        System.out.print("Ingrese el pago: ");
        double pago = sc.nextDouble();

        if (pago >= total) {
            System.out.println("Cambio: $" + (pago - total));
        } else {
            System.out.println("Fondos insuficientes.");
        }
        sc.close();
    }
}
