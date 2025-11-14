import java.util.Scanner;

    // Parent class
    class Parent {
        void message() {
            System.out.println("This is the PARENT message.");
        }
    }

    // Child class overriding the message() method
    class Child extends Parent {
        @Override
        void message() {
            System.out.println("This is the CHILD message.");
        }
    }

    public class OverridingExample {
        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            System.out.println("Choose which message to display:");
            System.out.println("1. Parent Message");
            System.out.println("2. Child Message");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            Parent obj;  // Parent reference

            if (choice == 1) {
                obj = new Parent();  // Parent object
            } else {
                obj = new Child();   // Child object
            }

            // Calls the appropriate version of message()
            obj.message();  // Runtime polymorphism

            sc.close();
        }
    }
