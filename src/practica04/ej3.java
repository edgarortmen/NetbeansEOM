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
public class ej3 {
    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        
        sc.useDelimiter("\n");
        
        System.out.println("Escribe tu nombre: ");
        String nombre = sc.next();
        
        System.out.println("Escribe tu direccion; ");
        String direccion = sc.next();
        
        System.out.println("Escribe tu numero de telefono: ");
        int numero  = sc.nextInt();
        
        System.out.println(nombre + " " + direccion + " " + numero);
    }
}
