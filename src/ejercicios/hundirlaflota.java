/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicios;

import java.util.Scanner;

/**
 *
 * @author edgarortmen
 */
public class hundirlaflota {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char[][] visible = new char[5][5];
        boolean[][] oculto = new boolean[5][5];

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                visible[i][j] = '-';
                oculto[i][j] = false;
            }
        }

        int filaBarco = (int) (Math.random() * 4);
        int columnaBarco = (int) (Math.random() * 4);

        oculto[filaBarco][columnaBarco] = true;
        oculto[filaBarco][columnaBarco + 1] = true;
        oculto[filaBarco + 1][columnaBarco] = true;
        oculto[filaBarco + 1][columnaBarco + 1] = true;

        int tocado = 0;

        while (tocado < 4) {
            System.out.println("   A B C D E");
            for (int i = 0; i < 5; i++) {
                System.out.print((i + 1) + "  ");
                for (int j = 0; j < 5; j++) {
                    System.out.print(visible[i][j] + " ");
                }
                System.out.println();
            }

            System.out.println("Introduce una coordenada (Ejemplo: 1A): ");
            String entrada = sc.next();
            entrada = entrada.toUpperCase();

            char fChar = entrada.charAt(0);
            char cChar = entrada.charAt(1);

            int fila = fChar - '1';
            int col = cChar - 'A';

            if (fila >= 0 && fila < 5 && col >= 0 && col < 5) {
                if (oculto[fila][col] == true) {
                    visible[fila][col] = '*';
                    tocado = tocado + 1;
                } else {
                    visible[fila][col] = 'x';
                }
            }

            System.out.println("   A B C D E");
            for (int i = 0; i < 5; i++) {
                System.out.print((i + 1) + "  ");
                for (int j = 0; j < 5; j++) {
                    System.out.print(visible[i][j] + " ");
                }
                System.out.println();
            }

            System.out.println("Has hundido el barco");
        }
    }

}
