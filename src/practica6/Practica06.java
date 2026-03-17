/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica6;

import java.util.Scanner;

/**
 *
 * @author edgarortmen
 */
public class Practica06 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Choose exercise:");
        System.out.println("1. Quiz");
        System.out.println("2. Palindrome (Capicua)");
        System.out.println("3. Digits count");
        System.out.println("4. Minutes until the weekend");
        System.out.println("5. Invoice");
        int option = sc.nextInt();

        switch (option) {
            case 1:
                int points = 0;
                System.out.println("What is 2 + 3? (1: 2, 2: 5, 3: 6)");
                int a1 = sc.nextInt();
                if (a1 == 2) {
                    points++;
                }
                System.out.println("What is 10 - 7? (1: 2, 2: 3, 3: 4)");
                int a2 = sc.nextInt();
                if (a2 == 2) {
                    points++;
                }
                System.out.println("Your score is: " + points + "/2");
                break;
            case 2:
                System.out.println("Enter a 3-digit number:");
                int number = sc.nextInt();
                int units = number % 10;
                int hundreds = number / 100;
                if (hundreds == units) {
                    System.out.println("It is a palindrome");
                } else {
                    System.out.println("It is not a palindrome");
                }
                break;
            case 3:
                System.out.println("Enter a number between 1 and 99999:");
                int num = sc.nextInt();
                if (num < 10) {
                    System.out.println("It has 1 digit");
                } else if (num < 100) {
                    System.out.println("It has 2 digits");
                } else if (num < 1000) {
                    System.out.println("It has 3 digits");
                } else if (num < 10000) {
                    System.out.println("It has 4 digits");
                } else {
                    System.out.println("It has 5 digits");
                }
                break;
            case 4:
                System.out.println("Which day is it? (1=Monday, 2=Tuesday, 3=Wednesday, 4=Thursday, 5=Friday):");
                int day = sc.nextInt();
                System.out.println("Hour:");
                int hour = sc.nextInt();
                System.out.println("Minutes:");
                int minute = sc.nextInt();

                int minToFriday = 0;
                if (day == 1) {
                    minToFriday = (4 * 24 * 60 + 15 * 60) - (hour * 60 + minute);
                }
                if (day == 2) {
                    minToFriday = (3 * 24 * 60 + 15 * 60) - (hour * 60 + minute);
                }
                if (day == 3) {
                    minToFriday = (2 * 24 * 60 + 15 * 60) - (hour * 60 + minute);
                }
                if (day == 4) {
                    minToFriday = (1 * 24 * 60 + 15 * 60) - (hour * 60 + minute);
                }
                if (day == 5) {
                    minToFriday = (15 * 60) - (hour * 60 + minute);
                }
                System.out.println("Minutes until the weekend: " + minToFriday);
                break;
            case 5:
                System.out.println("Base amount:");
                double base = sc.nextDouble();

                System.out.println("Choose VAT type: (1) general (21%), (2) reduced (10%), (3) super-reduced (4%)");
                int vatType = sc.nextInt();
                double vat = 0.0;
                if (vatType == 1) {
                    vat = 0.21;
                } else if (vatType == 2) {
                    vat = 0.10;
                } else if (vatType == 3) {
                    vat = 0.04;
                }
                double vatAmount = base * vat;
                double priceWithVat = base + vatAmount;

                System.out.println("Choose promo: (1) noPromo, (2) half, (3) fixDiscount, (4) percentage");
                int promo = sc.nextInt();
                double discount = 0.0;
                if (promo == 1) {
                    discount = 0.0;
                }
                if (promo == 2) {
                    discount = priceWithVat / 2.0;
                }
                if (promo == 3) {
                    discount = 5.0;
                }
                if (promo == 4) {
                    discount = priceWithVat * 0.05;
                }
                double total = priceWithVat - discount;

                System.out.println("Base amount: " + base);
                System.out.println("VAT (" + (int) (vat * 100) + "%): " + vatAmount);
                System.out.println("Price with VAT: " + priceWithVat);
                System.out.println("Discount: " + discount);
                System.out.println("TOTAL: " + total);
                break;
            default:
                System.out.println("Invalid option.");
        }
    }
}
