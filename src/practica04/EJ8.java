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
public class EJ8 {
    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        
        sc.useDelimiter("\n");
        
        System.out.println("Cuanto cobras por hora?: ");
        int euros = sc.nextInt();
        System.out.println("Cuantas horas haces semanalmente?: ");
        int horas = sc.nextInt();
        int salario = euros * horas;
        
        System.out.println("Tu salario semanal es de: " + salario);
        
    }
}
