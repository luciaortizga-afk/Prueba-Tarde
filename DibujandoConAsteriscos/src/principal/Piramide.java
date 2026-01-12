package principal;

import java.util.Scanner;

public class Piramide {
	
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce la altura de la pirámide: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) { // Bucle para cada fila
            // Imprimir espacios antes de los asteriscos
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            // Imprimir los asteriscos
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }

            System.out.println(); // Salto de línea al final de la fila
        }

        sc.close();
    }
}


