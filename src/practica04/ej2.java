/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica04;

/**
 *
 * @author edgarortmen
 */
import java.util.Scanner;

public class ej2 {
    
    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        sc.useDelimiter("\n");
        
        System.out.println("Como te llamas?: ");
        
        String nombre = sc.next();
        
        System.out.println("Hola " + nombre + "!");
    }
}
