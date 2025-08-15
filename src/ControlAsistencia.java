import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ControlAsistencia {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> presentes = new ArrayList<>();
        List<String> ausentes = new ArrayList<>();

        System.out.print("Ingrese el número total de estudiantes: ");
        int total = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= total; i++) {
            System.out.print("Nombre del estudiante " + i + ": ");
            String nombre = sc.nextLine();
            System.out.print("¿Está presente? (si/no): ");
            String asistencia = sc.nextLine().toLowerCase();

            if (asistencia.equals("si")) {
                presentes.add(nombre);
            } else {
                ausentes.add(nombre);
            }
        }

        System.out.println("\nPresentes: " + presentes);
        System.out.println("Ausentes: " + ausentes);
        sc.close();
    }
}
