package principal;

import java.util.Scanner;

public class Cuadrado {
	
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce el tamaño del cuadrado: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) { // Bucle para filas
            for (int j = 1; j <= n; j++) { // Bucle para columnas
                // Condición para bordes
                if (i == 1 || i == n || j == 1 || j == n) {
                    System.out.print("*");
                } else {
                    System.out.print(" "); // Espacios internos
                }
            }
            System.out.println(); // Salto de línea al final de la fila
        }

        sc.close();
    }
}


