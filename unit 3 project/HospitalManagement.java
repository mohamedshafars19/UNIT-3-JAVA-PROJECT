import java.util.Scanner;

// Parent class
abstract class Person {
    protected String name;
    protected int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void showBasicDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    // Polymorphic method
    abstract void getRoleDetails();
}

// Child class: Doctor
class Doctor extends Person {
    private String specialization;

    Doctor(String name, int age, String specialization) {
        super(name, age);
        this.specialization = specialization;
    }

    @Override
    void getRoleDetails() {
        System.out.println("Role: Doctor");
        System.out.println("Specialization: " + specialization);
    }
}

// Child class: Patient
class Patient extends Person {
    private String disease;

    Patient(String name, int age, String disease) {
        super(name, age);
        this.disease = disease;
    }

    @Override
    void getRoleDetails() {
        System.out.println("Role: Patient");
        System.out.println("Disease: " + disease);
    }
}

// Main class
public class HospitalManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter person type (doctor/patient): ");
        String type = sc.nextLine().toLowerCase();

        System.out.println("Enter name: ");
        String name = sc.nextLine();

        System.out.println("Enter age: ");
        int age = sc.nextInt();
        sc.nextLine(); // clear buffer

        Person p; // parent reference (polymorphism)

        if (type.equals("doctor")) {
            System.out.println("Enter specialization: ");
            String specialization = sc.nextLine();
            p = new Doctor(name, age, specialization);

        } else if (type.equals("patient")) {
            System.out.println("Enter disease: ");
            String disease = sc.nextLine();
            p = new Patient(name, age, disease);

        } else {
            System.out.println("Invalid person type");
            sc.close();
            return;
        }

        System.out.println("\n----- Hospital Details -----");
        p.showBasicDetails();
        p.getRoleDetails();

        sc.close();
    }
}