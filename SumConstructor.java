import java.util.Scanner;

public class SumConstructor {
    SumConstructor(int a, int b) {
        int sum = a + b;
        System.out.println("Sum = " + sum);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();
        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();
        SumConstructor obj = new SumConstructor(num1, num2);
        sc.close();
    }
}

