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
public class EJ6 {
    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        sc.useDelimiter("\n");
        
        System.out.println("Dame una string: ");
        String valor1 = sc.next();
        System.out.println("Dame un char: ");
        char valor2 = sc.next().charAt(0);
        
        System.out.println("Tu frase es: " + valor1 + valor2);
        
    }
}
