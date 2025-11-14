import java.util.Scanner;

public class person {
    static class Person {
        String name;
        int age;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Person p = new Person();
        System.out.print("Enter your name: ");
        p.name = sc.nextLine();
        System.out.print("Enter your age: ");
        p.age = sc.nextInt();
        System.out.println("\n--- Person Details ---");
        System.out.println("Name: " + p.name);
        System.out.println("Age: " + p.age);
        sc.close();
    }
}
