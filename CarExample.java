import java.util.Scanner;

public class CarExample {
    String brand;
    CarExample() {
        brand = "BMW";
    }
    CarExample(String brand) {
        this.brand = brand;
    }
    void display() {
        System.out.println("Car Brand: " + brand);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CarExample car1 = new CarExample();
        car1.display();
        System.out.print("Enter car brand: ");
        String userBrand = sc.nextLine();
        CarExample car2 = new CarExample(userBrand);
        car2.display();
        sc.close();
    }
}
