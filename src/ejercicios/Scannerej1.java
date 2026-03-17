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
public class Scannerej1 {
    
    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("Escribe un numero: ");
        int valor1 = sc.nextInt();
        
        System.out.println("Escribe otro numero: ");
        int valor2 = sc.nextInt();
        
        int suma = valor1 + valor2;
        int resta = valor1 - valor2;
        int division = valor1 / valor2;
        int multiplicacion = valor1 * valor2;
        
        System.out.println("La suma de " + valor1 + " y " + valor2 + " da " + suma);   
        System.out.println("La resta de " + valor1 + " y " + valor2 + " da " + resta);   
        System.out.println("La division de " + valor1 + " y " + valor2 + " da " + division);   
        System.out.println("La multiplicacion de " + valor1 + " y " + valor2 + " da " + multiplicacion);   
    }
}
