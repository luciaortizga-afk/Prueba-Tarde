package principal;

import java.util.Scanner;

public class Triangulo {
	
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce la altura del triángulo: ");
        int n = sc.nextInt();  // Leemos la altura

        // Bucle para cada fila
        for (int i = 1; i <= n; i++) {
            // Bucle para imprimir los asteriscos de cada fila
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            // Salto de línea al final de la fila
            System.out.println();
        }

        sc.close();
    }
}


