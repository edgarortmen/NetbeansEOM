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
public class ej4 {
    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        
        System.out.println("Que moneda quieres convertir?: ");
        String moneda1 = sc.next();
        
        System.out.println("A que moneda la quieres convertir?: ");
        String moneda2 = sc.next();
        
        System.out.println("Cuanto quieres convertir?: ");
        int cantidad = sc.nextInt();
        
        System.out.println("Introduce el valor diferencial: ");
        double valor = sc.nextDouble();
        
        double conversion = cantidad * valor;
        
        System.out.println("La conversion de " + moneda1 + " a " + moneda2 + "es de: " + conversion);
        
    }
}
