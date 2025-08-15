import java.util.Scanner;

public class CalculadoraDescuentos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el precio del producto: ");
        double precio = sc.nextDouble();

        for (int descuento = 10; descuento <= 50; descuento += 10) {
            double precioConDesc = precio - (precio * descuento / 100);
            System.out.println("Descuento " + descuento + "%: $" + precioConDesc);
        }

        sc.close();
    }
}
