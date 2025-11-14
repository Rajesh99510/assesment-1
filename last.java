import java.util.Scanner;

class Calculator {

    // Method 1: Add 2 numbers
    int add(int a, int b) {
        return a + b;
    }

    // Method 2: Add 3 numbers
    int add(int a, int b, int c) {
        return a + b + c;
    }
}

public class last{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Calculator calc = new Calculator();

        System.out.println("Choose an option:");
        System.out.println("1. Add 2 numbers");
        System.out.println("2. Add 3 numbers");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            // Input for 2 numbers
            System.out.print("Enter first number: ");
            int n1 = sc.nextInt();

            System.out.print("Enter second number: ");
            int n2 = sc.nextInt();

            int result = calc.add(n1, n2);
            System.out.println("Sum of 2 numbers = " + result);

        } else if (choice == 2) {
            // Input for 3 numbers
            System.out.print("Enter first number: ");
            int n1 = sc.nextInt();

            System.out.print("Enter second number: ");
            int n2 = sc.nextInt();

            System.out.print("Enter third number: ");
            int n3 = sc.nextInt();

            int result = calc.add(n1, n2, n3);
            System.out.println("Sum of 3 numbers = " + result);

        } else {
            System.out.println("Invalid choice!");
        }

        sc.close();
    }
}

