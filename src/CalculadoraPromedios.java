import java.util.Scanner;

public class CalculadoraPromedios {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuántas calificaciones desea ingresar?: ");
        int cantidad = sc.nextInt();
        double suma = 0;

        for (int i = 1; i <= cantidad; i++) {
            System.out.print("Nota " + i + ": ");
            double nota = sc.nextDouble();
            suma += nota;
        }

        double promedio = suma / cantidad;
        System.out.println("Promedio: " + promedio);

        if (promedio < 6) {
            System.out.println("Reprobado");
        } else if (promedio < 8) {
            System.out.println("Aprobado");
        } else {
            System.out.println("Excelente");
        }

        sc.close();
    }
}
