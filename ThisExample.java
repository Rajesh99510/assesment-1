import java.util.Scanner;

public class ThisExample {
    int age;
    void setAge(int age) {
        this.age = age;
    }
    void display() {
        System.out.println("Your age is: " + age);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ThisExample obj = new ThisExample();
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        obj.setAge(age);
        obj.display();
        sc.close();
    }
}
