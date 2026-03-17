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
public class arrays2d {
    
    static Scanner sc = new Scanner(System.in);
    static final int PAISES = 7;
    static final int MEDALLAS = 3;
    
    public static void main (String[] args) {
        String[] paises = {"ESPANYA","ANDORRA", "ITALIA", "CANADA", "CHILE", "ISRAEL", "PALESTINA"};
        
        int[][] medallero = {{4,8,2},{6,7,8},{10,5,2},{4,7,8},{3,8,4},{0,0,7},{12,4,17}};
        
        System.out.println(paises);
        
//        System.out.println("BRONCE\t" + "PLATA\t" + "ORO\t");
//        for (int fila = 0; fila < PAISES; fila++) {
//            for (int columna = 0; columna < MEDALLAS; columna++) {
//                System.out.print(medallero[fila][columna] + "\t");
//            }
//            System.out.println("");
        }
    }

}
