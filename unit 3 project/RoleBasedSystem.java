// Single-file Role Based System using Inheritance & Polymorphism

abstract class Employee {
    protected int id;
    protected String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    abstract void showRole();

    void showDetails() {
        System.out.println("ID: " + id + ", Name: " + name);
    }
}

// Employee Roles
class Admin extends Employee {
    Admin(int id, String name) {
        super(id, name);
    }

    @Override
    void showRole() {
        System.out.println("Role: Admin");
    }
}

class Trainer extends Employee {
    Trainer(int id, String name) {
        super(id, name);
    }

    @Override
    void showRole() {
        System.out.println("Role: Trainer");
    }
}

class Student extends Employee {
    Student(int id, String name) {
        super(id, name);
    }

    @Override
    void showRole() {
        System.out.println("Role: Student");
    }
}

// Course
abstract class Course {
    String courseName;

    Course(String courseName) {
        this.courseName = courseName;
    }

    abstract void accessType();
}

class PaidCourse extends Course {
    PaidCourse(String courseName) {
        super(courseName);
    }

    @Override
    void accessType() {
        System.out.println(courseName + " : Full Access");
    }
}

class FreeCourse extends Course {
    FreeCourse(String courseName) {
        super(courseName);
    }

    @Override
    void accessType() {
        System.out.println(courseName + " : Limited Access");
    }
}

// Account
abstract class Account {
    double balance;

    Account(double balance) {
        this.balance = balance;
    }

    abstract void permission();
}

class AdminAccount extends Account {
    AdminAccount(double balance) {
        super(balance);
    }

    @Override
    void permission() {
        System.out.println("Admin Account: Full Control");
    }
}

class StudentAccount extends Account {
    StudentAccount(double balance) {
        super(balance);
    }

    @Override
    void permission() {
        System.out.println("Student Account: View Only");
    }
}

// Main Class (ONLY public class)
public class RoleBasedSystem {
    public static void main(String[] args) {

        // Employee Polymorphism
        Employee e1 = new Admin(101, "Alice");
        Employee e2 = new Trainer(102, "Bob");
        Employee e3 = new Student(103, "Charlie");

        e1.showDetails();
        e1.showRole();

        e2.showDetails();
        e2.showRole();

        e3.showDetails();
        e3.showRole();

        System.out.println("-----");

        // Course Polymorphism
        Course c1 = new PaidCourse("Java");
        Course c2 = new FreeCourse("HTML");

        c1.accessType();
        c2.accessType();

        System.out.println("-----");

        // Account Polymorphism
        Account a1 = new AdminAccount(50000);
        Account a2 = new StudentAccount(2000);

        a1.permission();
        a2.permission();
    }
}