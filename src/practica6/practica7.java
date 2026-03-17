/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica6;

/**
 *
 * @author edgarortmen
 */
import java.util.Scanner;

public class practica7 {

    import java.util.Scanner ;

    public class Practica06 {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("1-Test\n2-Capicua\n3-Digits\n4-Minutes until weekend\n5-Invoice");
            System.out.print("Option: ");
            int option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1:
                    int points = 0;
                    System.out.println("1: How much is 5+3? (a/b/c/d)");
                    char r1 = sc.nextLine().charAt(0);
                    if (r1 == 'b') {
                        points++;
                    }
                    System.out.println("2: Word to create a class? (a/b/c/d)");
                    char r2 = sc.nextLine().charAt(0);
                    if (r2 == 'a') {
                        points++;
                    }
                    System.out.println("3: Data type for text? (a/b/c/d)");
                    char r3 = sc.nextLine().charAt(0);
                    if (r3 == 'b') {
                        points++;
                    }
                    System.out.println("4: Main in Java? (a/b/c/d)");
                    char r4 = sc.nextLine().charAt(0);
                    if (r4 == 'b') {
                        points++;
                    }
                    System.out.println("5: int? (a/b/c/d)");
                    char r5 = sc.nextLine().charAt(0);
                    if (r5 == 'a') {
                        points++;
                    }
                    System.out.println("Final score: " + points + "/5");
                    break;
                case 2:
                    System.out.print("Enter a 3-digit number: ");
                    int num = sc.nextInt();
                    sc.nextLine();
                    if (num >= 100) {
                        if (num <= 999) {
                            int u = num % 10;
                            int c = num / 100;
                            if (u == c) {
                                System.out.println("It is a Capicua");
                            } else {
                                System.out.println("It is NOT a Capicua");
                            }
                        } else {
                            System.out.println("Not a 3-digit number");
                        }
                    } else {
                        System.out.println("Not a 3-digit number");
                    }
                    break;
                case 3:
                    System.out.print("Number: ");
                    int n = sc.nextInt();
                    sc.nextLine();
                    if (n <= 99999) {
                        int digits = 0, temp = Math.abs(n);
                        if (temp == 0) {
                            digits = 1;
                        } else {
                            while (temp > 0) {
                                temp = temp / 10;
                                digits++;
                            }
                        }
                        System.out.println("Digits: " + digits);
                    } else {
                        System.out.println("Only up to 5 digits");
                    }
                    break;
                case 4:
                    System.out.print("Day: ");
                    String day = sc.nextLine();
                    System.out.print("Hour: ");
                    int h = sc.nextInt();
                    System.out.print("Minutes: ");
                    int m = sc.nextInt();
                    sc.nextLine();
                    int currentMins = 0;
                    if (day.equalsIgnoreCase("Monday")) {
                        currentMins = h * 60 + m;
                    } else if (day.equalsIgnoreCase("Tuesday")) {
                        currentMins = 24 * 60 + h * 60 + m;
                    } else if (day.equalsIgnoreCase("Wednesday")) {
                        currentMins = 2 * 24 * 60 + h * 60 + m;
                    } else if (day.equalsIgnoreCase("Thursday")) {
                        currentMins = 3 * 24 * 60 + h * 60 + m;
                    } else if (day.equalsIgnoreCase("Friday")) {
                        currentMins = 4 * 24 * 60 + h * 60 + m;
                    } else {
                        System.out.println("Invalid day");
                        currentMins = -1;
                    }
                    int weekendStart = 4 * 24 * 60 + 15 * 60;
                    if (currentMins != -1) {
                        int minutes = weekendStart - currentMins;
                        System.out.println("Minutes until weekend: " + minutes);
                    }
                    break;
                case 5:
                    System.out.print("Tax base: ");
                    double base = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("VAT (g=general, r=reduced, s=super-reduced): ");
                    char vatType = sc.nextLine().charAt(0);
                    System.out.print("Promo (n=noPromo, h=half, f=fixDiscount, p=percentage): ");
                    char promo = sc.nextLine().charAt(0);

                    double vat = 0;
                    if (vatType == 'g') {
                        vat = 0.21;
                    } else if (vatType == 'r') {
                        vat = 0.10;
                    } else if (vatType == 's') {
                        vat = 0.04;
                    }

                    double withVat = base + base * vat;
                    double discount = 0;
                    if (promo == 'n') {
                        discount = 0;
                    }
                    if (promo == 'h') {
                        discount = withVat / 2;
                    }
                    if (promo == 'f') {
                        discount = 5;
                    }
                    if (promo == 'p') {
                        discount = withVat * 0.05;
                    }
                    double total = withVat - discount;
                    System.out.printf("Tax base: %.2f\nVAT: %.2f\nPrice+VAT: %.2f\nDiscount: %.2f\nTOTAL: %.2f\n", base, base * vat, withVat, discount, total);
                    break;
                default:
                    System.out.println("Invalid option");
            }
        }
    }
}
