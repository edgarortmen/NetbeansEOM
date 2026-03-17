/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author edgarortmen
 */
import java.util.Scanner;

public class bucles {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int option;

        do {
            System.out.println("EXERCISES MENU:");
            System.out.println("1. Multiples between 0 and 100");
            System.out.println("2. Count from N down to 0 by 10");
            System.out.println("3. Multiplication table");
            System.out.println("4. Square and cube of numbers");
            System.out.println("5. Number of digits");
            System.out.println("6. Guess the number");
            System.out.println("7. Power of a number (without Math.pow)");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            option = sc.nextInt();

            switch (option) {
                case 1:
                    exercise1(sc);
                    break;
                case 2:
                    exercise2(sc);
                    break;
                case 3:
                    exercise3(sc);
                    break;
                case 4:
                    exercise4(sc);
                    break;
                case 5:
                    exercise5(sc);
                    break;
                case 6:
                    exercise6(sc);
                    break;
                case 7:
                    exercise7(sc);
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Incorrect option");
            }
            System.out.println();
        } while (option != 0);
        sc.close();
    }

    // Exercise 1
    public static void exercise1(Scanner sc) {
        System.out.print("Enter an integer: ");
        int num = sc.nextInt();
        System.out.println("[1] Using for\n[2] Using while\n[3] Using do-while");
        System.out.print("Choose an option: ");
        int type = sc.nextInt();
        switch (type) {
            case 1:
                for (int i = 0; i <= 100; i++) {
                    if (i % num == 0) {
                        System.out.print(i + " ");
                    }
                }
                break;
            case 2:
                int i = 0;
                while (i <= 100) {
                    if (i % num == 0) {
                        System.out.print(i + " ");
                    }
                    i++;
                }
                break;
            case 3:
                int j = 0;
                do {
                    if (j % num == 0) {
                        System.out.print(j + " ");
                    }
                    j++;
                } while (j <= 100);
                break;
            default:
                System.out.println("Incorrect option");
                return;
        }
        System.out.println();
    }

    // Exercise 2
    public static void exercise2(Scanner sc) {
        System.out.print("Enter an integer greater than 10: ");
        int N = sc.nextInt();
        if (N <= 10) {
            System.out.println("Number must be greater than 10.");
            return;
        }
        System.out.println("Counting down by 10 from " + N + " to 0");
        System.out.println("[1] Using for\n[2] Using while\n[3] Using do-while");
        System.out.print("Choose an option: ");
        int type = sc.nextInt();
        switch (type) {
            case 1:
                for (int i = N; i >= 0; i -= 10) {
                    System.out.print(i + " ");
                }
                break;
            case 2:
                int i = N;
                while (i >= 0) {
                    System.out.print(i + " ");
                    i -= 10;
                }
                break;
            case 3:
                int j = N;
                do {
                    System.out.print(j + " ");
                    j -= 10;
                } while (j >= 0);
                break;
            default:
                System.out.println("Incorrect option");
                return;
        }
        System.out.println();
    }

    public static void exercise3(Scanner sc) {
        System.out.print("Enter a number for the multiplication table: ");
        int num = sc.nextInt();
        for (int i = 0; i <= 10; i++) {
            System.out.println(num + " x " + i + " = " + (num * i));
        }
    }

    public static void exercise4(Scanner sc) {
        System.out.print("Enter a number: ");
        int base = sc.nextInt();
        System.out.printf("%-10s%-10s%-10s\n", "Number", "Square", "Cube");
        for (int i = base; i < base + 5; i++) {
            System.out.printf("%-10d%-10d%-10d\n", i, i * i, i * i * i);
        }
    }

    public static void exercise5(Scanner sc) {
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int absNum = Math.abs(num);
        int digits = (num == 0) ? 1 : 0;
        while (absNum > 0) {
            absNum /= 10;
            digits++;
        }
        System.out.println("The number has " + digits + " digits.");
    }

    public static void exercise6(Scanner sc) {
        int randomNum = (int) (Math.random() * 11);
        int attempts = 3, guess = -1, count = 0;
        boolean win = false;

        while (count < attempts && !win) {
            System.out.print("Guess the number (attempt " + (count + 1) + "): ");
            guess = sc.nextInt();
            if (guess == randomNum) {
                System.out.println("Correct! You guessed it!");
                win = true;
            } else {
                System.out.println("Incorrect.");
            }
            count++;
        }
        if (!win) {
            System.out.println("The number was: " + randomNum);
        }
    }


    public static void exercise7(Scanner sc) {
        System.out.print("Enter the base: ");
        int base = sc.nextInt();
        System.out.print("Enter the exponent: ");
        int exp = sc.nextInt();
        double res = 1.0;
        if (exp > 0) {
            for (int i = 0; i < exp; i++) {
                res *= base;
            }
            System.out.println(base + "^" + exp + " = " + (int) res);
        } else if (exp == 0) {
            System.out.println(base + "^0 = 1");
        } else {
            for (int i = 0; i < -exp; i++) {
                res *= base;
            }
            System.out.println(base + "^" + exp + " = 1/" + (int) res);
        }
    }
}


