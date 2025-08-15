import java.util.Random;
import java.util.Scanner;

public class GeneradorContrasenas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()";

        System.out.print("Ingrese la longitud de la contraseña: ");
        int longitud = sc.nextInt();

        StringBuilder contraseña = new StringBuilder();
        Random random = new Random();

        for (int i = 0; i < longitud; i++) {
            int index = random.nextInt(caracteres.length());
            contraseña.append(caracteres.charAt(index));
        }

        System.out.println("Contraseña generada: " + contraseña);
        sc.close();
    }
}
