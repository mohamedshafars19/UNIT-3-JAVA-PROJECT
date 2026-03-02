import java.util.Scanner;

// Parent class
abstract class Vehicle {
    protected String brand;
    protected int speed;

    Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    abstract void move();

    void showDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed + " km/h");
    }
}

// Child class: Car
class Car extends Vehicle {
    Car(String brand, int speed) {
        super(brand, speed);
    }

    @Override
    void move() {
        System.out.println("Car is moving on four wheels");
    }
}

// Child class: Bike
class Bike extends Vehicle {
    Bike(String brand, int speed) {
        super(brand, speed);
    }

    @Override
    void move() {
        System.out.println("Bike is moving on two wheels");
    }
}

// Main class
public class VehicleHierarchy {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter vehicle type (car/bike): ");
        String type = sc.nextLine().toLowerCase();

        System.out.println("Enter brand: ");
        String brand = sc.nextLine();

        System.out.println("Enter speed: ");
        int speed = sc.nextInt();

        Vehicle v; // parent reference (polymorphism)

        if (type.equals("car")) {
            v = new Car(brand, speed);
        } else if (type.equals("bike")) {
            v = new Bike(brand, speed);
        } else {
            System.out.println("Invalid vehicle type");
            sc.close();
            return;
        }

        System.out.println("----- Vehicle Details -----");
        v.showDetails();
        v.move();

        sc.close();
    }
}