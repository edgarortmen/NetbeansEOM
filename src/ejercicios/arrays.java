package ejercicios;

import java.util.Scanner;

public class arrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int option;

        do {
            System.out.println("===== ARRAYS MENU =====");
            System.out.println("1. Exercise 1");
            System.out.println("2. Exercise 2");
            System.out.println("3. Exercise 3");
            System.out.println("4. Exercise 4");
            System.out.println("5. Exercise 5");
            System.out.println("6. Exercise 6");
            System.out.println("7. Exercise 7");
            System.out.println("8. Exercise 8");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            while (!sc.hasNextInt()) {
                System.out.println("You must enter a number.");
                sc.nextLine();
            }

            option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1:
                    exercise1(sc);
                    break;
                case 2:
                    exercise2();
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
                case 8:
                    exercise8(sc);
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid option.");
                    break;
            }

            System.out.println();
        } while (option != 0);

        sc.close();
    }

    public static void exercise1(Scanner sc) {
        int[] numbers = new int[10];

        System.out.println("Enter 10 numbers:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Number " + (i + 1) + ": ");
            while (!sc.hasNextInt()) {
                System.out.println("You must enter an integer.");
                sc.nextLine();
            }
            numbers[i] = sc.nextInt();
        }
        sc.nextLine();

        System.out.println("Numbers in reverse order:");
        for (int i = 9; i >= 0; i--) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println();
    }

    public static void exercise2() {
        int[] number = new int[20];
        int[] square = new int[20];
        int[] cube = new int[20];

        for (int i = 0; i < 20; i++) {
            number[i] = (int) (Math.random() * 101);
            square[i] = number[i] * number[i];
            cube[i] = number[i] * number[i] * number[i];
        }

        System.out.printf("%-10s%-10s%-10s%n", "Number", "Square", "Cube");
        for (int i = 0; i < 20; i++) {
            System.out.printf("%-10d%-10d%-10d%n", number[i], square[i], cube[i]);
        }
    }

    public static void exercise3(Scanner sc) {
        int[] numbers = new int[10];

        System.out.println("Enter 10 numbers:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Number " + (i + 1) + ": ");
            while (!sc.hasNextInt()) {
                System.out.println("You must enter an integer.");
                sc.nextLine();
            }
            numbers[i] = sc.nextInt();
        }
        sc.nextLine();

        int max = numbers[0];
        int min = numbers[0];

        for (int i = 1; i < 10; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
            if (numbers[i] < min) {
                min = numbers[i];
            }
        }

        System.out.println("Results:");
        for (int i = 0; i < 10; i++) {
            System.out.print(numbers[i]);
            if (numbers[i] == max) {
                System.out.print(" maximum");
            }
            if (numbers[i] == min) {
                System.out.print(" minimum");
            }
            System.out.println();
        }
    }

    public static void exercise4(Scanner sc) {
        String[] words = new String[15];

        System.out.println("Enter 15 words:");
        for (int i = 0; i < 15; i++) {
            System.out.print("Word " + (i + 1) + ": ");
            words[i] = sc.nextLine();
        }

        String last = words[14];

        for (int i = 14; i > 0; i--) {
            words[i] = words[i - 1];
        }
        words[0] = last;

        System.out.println("Rotated array:");
        for (int i = 0; i < 15; i++) {
            System.out.println("Pos " + i + ": " + words[i]);
        }
    }

    public static void exercise5(Scanner sc) {
        int[] numbers = new int[100];

        for (int i = 0; i < 100; i++) {
            numbers[i] = (int) (Math.random() * 21);
        }

        System.out.println("Generated numbers:");
        for (int i = 0; i < 100; i++) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println();

        System.out.print("Value to replace: ");
        while (!sc.hasNextInt()) {
            System.out.println("You must enter an integer.");
            sc.nextLine();
        }
        int a = sc.nextInt();

        System.out.print("New value: ");
        while (!sc.hasNextInt()) {
            System.out.println("You must enter an integer.");
            sc.nextLine();
        }
        int b = sc.nextInt();
        sc.nextLine();

        System.out.println("Numbers after replacement:");
        for (int i = 0; i < 100; i++) {
            if (numbers[i] == a) {
                System.out.print("\"" + b + "\" ");
            } else {
                System.out.print(numbers[i] + " ");
            }
        }
        System.out.println();
    }

    public static void exercise6(Scanner sc) {
        int[] numbers = new int[8];

        System.out.println("Enter 8 integers:");
        for (int i = 0; i < 8; i++) {
            System.out.print("Number " + (i + 1) + ": ");
            while (!sc.hasNextInt()) {
                System.out.println("You must enter an integer.");
                sc.nextLine();
            }
            numbers[i] = sc.nextInt();
        }
        sc.nextLine();

        for (int i = 0; i < 8; i++) {
            String type = (numbers[i] % 2 == 0) ? "even" : "odd";
            System.out.println(numbers[i] + " -> " + type);
        }
    }

    public static void exercise7(Scanner sc) {
        int[] numbers = new int[10];

        System.out.println("Enter 10 numbers:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Number " + (i + 1) + ": ");
            while (!sc.hasNextInt()) {
                System.out.println("You must enter an integer.");
                sc.nextLine();
            }
            numbers[i] = sc.nextInt();
        }
        sc.nextLine();

        System.out.println("Index Value");
        for (int i = 0; i < 10; i++) {
            System.out.println(i + " " + numbers[i]);
        }

        int[] primes = new int[10];
        int[] nonPrimes = new int[10];
        int primeCount = 0;
        int nonPrimeCount = 0;

        for (int i = 0; i < 10; i++) {
            if (isPrime(numbers[i])) {
                primes[primeCount] = numbers[i];
                primeCount++;
            } else {
                nonPrimes[nonPrimeCount] = numbers[i];
                nonPrimeCount++;
            }
        }

        int[] result = new int[10];
        int idx = 0;

        for (int i = 0; i < primeCount; i++) {
            result[idx] = primes[i];
            idx++;
        }
        for (int i = 0; i < nonPrimeCount; i++) {
            result[idx] = nonPrimes[i];
            idx++;
        }

        System.out.println("Array with primes first:");
        for (int i = 0; i < 10; i++) {
            System.out.println("Pos " + i + ": " + result[i]);
        }
    }

    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;

        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void exercise8(Scanner sc) {
        String[] words = new String[8];

        System.out.println("Enter 8 words:");
        for (int i = 0; i < 8; i++) {
            System.out.print("Word " + (i + 1) + ": ");
            words[i] = sc.nextLine().toLowerCase();
        }

        String[] colors = { "green", "red", "blue", "yellow", "orange", "pink", "black", "white", "purple" };

        String[] onlyColors = new String[8];
        String[] nonColors = new String[8];
        int idxColors = 0;
        int idxNonColors = 0;

        for (int i = 0; i < 8; i++) {
            if (isColor(words[i], colors)) {
                onlyColors[idxColors] = words[i];
                idxColors++;
            } else {
                nonColors[idxNonColors] = words[i];
                idxNonColors++;
            }
        }

        String[] result = new String[8];
        int idx = 0;

        for (int i = 0; i < idxColors; i++) {
            result[idx] = onlyColors[i];
            idx++;
        }
        for (int i = 0; i < idxNonColors; i++) {
            result[idx] = nonColors[i];
            idx++;
        }

        System.out.println("Final array (colors first):");
        for (int i = 0; i < 8; i++) {
            System.out.println("Pos " + i + ": " + result[i]);
        }
    }

    public static boolean isColor(String word, String[] colors) {
        for (String c : colors) {
            if (c.equals(word)) {
                return true;
            }
        }
        return false;
    }
}
