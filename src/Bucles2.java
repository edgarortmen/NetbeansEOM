/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author edgarortmen
 */
import java.util.Scanner;

public class Bucles2 {

    static Scanner sc = new Scanner(System.in);
    static boolean run = true;

    public static void main(String[] args) {
        sc.useDelimiter("\n");
        

        do {
            System.out.println("1. Exercice 1");
            System.out.println("2. Exercice 2");
            System.out.println("3. Exercice 3");
            System.out.println("4. Exercice 4");
            System.out.println("5. Exercice 5");
            System.out.println("6. Exercice 6");
            System.out.println("7. Exercice 7");

            System.out.print("Select an option: ");
            int option = sc.nextInt();

            switch (option) {
                case 1:
                    Exercice1();
                    break;
                case 2:
                    Exercice2();
                    break;
                case 3:
                    Exercice3();
                    break;
                case 4:
                    Exercice4();
                    break;
                case 5:
                    Exercice5();
                    break;
                case 6:
                    Exercice6();
                    break;
                case 7:
                    Exercice7();
                    break;
                default:
                    System.out.println("Invalid Input");
            }
            runAgain();
        } while (run);
    }
    static void runAgain() {
        System.out.print("Do you want to run it again? (y/n): ");
        char opt = sc.next().charAt(0);
        if (opt == 'n') {
            run = false;
        }
    }
    
    static int pow(int base, int exponent) {
        int result = 0;
        
        if (exponent == 0) {return 1;}
        for (int i = 0; i < exponent; i++) {
            if (result == 0) {
                result = base;
            }
            result = result * base;
        }
        return result;
    }

    static void Exercice1() {
        System.out.println("Dime un número entero: ");
        int numero = sc.nextInt();
        int suma = 0;
        int temporal = numero;
        
        while (temporal > 0) {
            int digito = temporal % 10;
            suma = suma + digito;
            temporal = temporal / 10;
        }
        System.out.println("La suma es de: " + suma);
        }
    }
    
    static void Exercice2() {
        System.out.print(" Enter an integer > 10: ");
        int num = sc.nextInt();
        System.out.println("Let's count numbers 10 by 10 between " + num);
        
        System.out.println("1. For");
        System.out.println("2. While");
        System.out.println("3. Do While");
        System.out.print("What loop do you want to use?: ");
        int opt = sc.nextInt();
        
        if (opt == 1) { // for loop
            for (int i = num; i >= 0 ; i-=10) {
                System.out.print(i + ", ");
            }
        } else if (opt == 2) { // while loop
            int i = num;
            while (i >= 0) {
                System.out.print(i + ", ");
                i -= 10;
            }
        } else if (opt == 3) { // do while loop
            int i = num;
            do {
                System.out.print(i + ", ");
                i -= 10;
            } while (i >= 0);
        }
        System.out.println("");
    }
    
    static void Exercice3() {
        System.out.print("Enter a integer: ");
        int num = sc.nextInt();
        for (int i = 1; i<=10; i++) {
            System.out.println(num + "*" + i + " = " + num+i);
        }
    }
    static void Exercice4() {
        System.out.print("Enter a 5 digit integer: ");
        String num = sc.next();
        System.out.printf("Digit", "Square", "Cube");
        for (int i = 0; i<num.length(); i++) {
            int digit = Integer.parseInt(String.valueOf(num.charAt(i)));
            
            double square = digit * digit;
            double cube = digit * digit * digit;
            
            System.out.printf(digit, square, cube);
        }
    }
    static void Exercice5() {
        System.out.print("Enter a integer: ");
        int num = sc.nextInt();
        String numString = String.valueOf(num);
        int digits = 0;
                
        if (num > 0) {
            digits = numString.length();
        } else {
            digits = numString.length() -1;
        }
        
        System.out.println(digits);
    }
    static void Exercice6() {
        int numAlumno = 1;
        
    } 
}
