/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica04;

import java.util.Scanner;
/**
 *
 * @author edgarortmen
 */
public class ej5 {
    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        
        sc.useDelimiter("\n");
        System.out.println("A que le quieres restar el iva?: ");
        int y = sc.nextInt();
        double x = (double) 21/100;
        double z = y - (y * x);
        System.out.println("El precio sin IVA es de: " + z);
    }
}
