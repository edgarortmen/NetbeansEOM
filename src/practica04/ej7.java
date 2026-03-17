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
public class ej7 {
    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        
        sc.useDelimiter("\n");
        
        System.out.println("Dime una letra para hacer una palabra de 5 letras: ");
        char letra1 = sc.next().charAt(0);
        
            System.out.println("Dame la siguiente letra: ");
            char letra2 = sc.next().charAt(0);
        
            System.out.println("Dame la siguiente letra: ");
            char letra3 = sc.next().charAt(0);
        
            System.out.println("Dame la siguiente letra: ");
            char letra4 = sc.next().charAt(0);
        
            System.out.println("Dame la ultima ltra: ");
            char letra5 = sc.next().charAt(0);
        
            System.out.println("Tu palabra formada es : " + letra1 + letra2 + letra3 + letra4 + letra5);
              
        }
    }