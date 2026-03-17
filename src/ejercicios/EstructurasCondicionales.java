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
public class EstructurasCondicionales {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        sc.useDelimiter("\n");

//        boolean finProg = false;
//        System.out.println("1.- Ejercicio 1");
//        System.out.println("2.- Ejercicio 2");
//        System.out.println("0.- Salir");
//
//        System.out.println("Opcion: ");
//        int opcion = sc.nextInt();
//
//        finProg = (opcion == 0);
//
//        System.out.println("finProg = " + finProg);
//
//        if (finProg == true) {
//            System.out.println("Adios");
        System.out.println("edad: ");
        int edad = sc.nextInt();
        
        if (edad >= 18) {
            System.out.println("puedes trabajar");
    }

}
}
