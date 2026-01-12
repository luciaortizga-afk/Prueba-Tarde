package principal;

import java.util.Scanner;

public class Diamante {
	
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce la altura del diamante (impar): ");
        int n = sc.nextInt();

        // Validamos que sea impar porque un diamante simétrico requiere una fila central única.
        if (n % 2 == 0) { 
            System.out.println("La altura debe ser un número impar.");
            sc.close();
            return;
        }

        int mitad = n / 2 + 1; // Número de filas de la mitad superior

        // Parte superior (pirámide)
        for (int i = 1; i <= mitad; i++) {
            for (int j = 1; j <= mitad - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // Parte inferior (triángulo invertido)
        for (int i = mitad - 1; i >= 1; i--) {
            for (int j = 1; j <= mitad - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        sc.close();
    }
}


