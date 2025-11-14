import java.util.Scanner;

class Grandfather {
    String gfName;

    void setGrandfatherName(String name) {
        this.gfName = name;
    }

    void showGrandfather() {
        System.out.println("Grandfather Name: " + gfName);
    }
}

class Father extends Grandfather {
    String fName;

    void setFatherName(String name) {
        this.fName = name;
    }

    void showFather() {
        System.out.println("Father Name: " + fName);
    }
}

class Son extends Father {
    String sName;

    void setSonName(String name) {
        this.sName = name;
    }

    void showSon() {
        System.out.println("Son Name: " + sName);
    }
}

public class FamilyInheritance {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Son obj = new Son();

        System.out.print("Enter Grandfather's name: ");
        String gf = sc.nextLine();
        obj.setGrandfatherName(gf);

        System.out.print("Enter Father's name: ");
        String f = sc.nextLine();
        obj.setFatherName(f);

        System.out.print("Enter Son's name: ");
        String s = sc.nextLine();
        obj.setSonName(s);

        System.out.println("\n--- Family Details ---");
        obj.showGrandfather();
        obj.showFather();
        obj.showSon();

        sc.close();
    }
}