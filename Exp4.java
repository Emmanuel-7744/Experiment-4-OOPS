package sample;
import java.util.Scanner;

class Employee {
    String empId, name, designation;
    double basicSalary;
    int workingDays;

    // Parameterized Constructor
    Employee(String empId, String name, String designation, double basicSalary, int workingDays) {
        this.empId = empId;
        this.name = name;
        this.designation = designation;
        this.basicSalary = basicSalary;
        this.workingDays = workingDays;
    }

    // Method to calculate monthly salary
    double calculateMonthlySalary() {
        double salary = basicSalary * workingDays;    // basic pay for number of days
        double bonus = salary * 0.10;                 // 10% performance bonus
        return salary + bonus;
    }

    // Method to display details
    void displayDetails() {
        System.out.println("\nEmployee ID: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Designation: " + designation);
        System.out.println("Monthly Salary (with 10% bonus): " + calculateMonthlySalary());
    }
}

public class EmployeeMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking input for two employees
        System.out.println("Enter details for Employee 1:");
        System.out.print("Employee ID: ");
        String id1 = sc.nextLine();
        System.out.print("Name: ");
        String name1 = sc.nextLine();
        System.out.print("Designation: ");
        String des1 = sc.nextLine();
        System.out.print("Basic Salary per day: ");
        double salary1 = sc.nextDouble();
        System.out.print("Working Days: ");
        int days1 = sc.nextInt();
        sc.nextLine();  // consume newline

        Employee e1 = new Employee(id1, name1, des1, salary1, days1);

        System.out.println("\nEnter details for Employee 2:");
        System.out.print("Employee ID: ");
        String id2 = sc.nextLine();
        System.out.print("Name: ");
        String name2 = sc.nextLine();
        System.out.print("Designation: ");
        String des2 = sc.nextLine();
        System.out.print("Basic Salary per day: ");
        double salary2 = sc.nextDouble();
        System.out.print("Working Days: ");
        int days2 = sc.nextInt();

        Employee e2 = new Employee(id2, name2, des2, salary2, days2);

        // Display monthly salary details
        System.out.println("\n--- Monthly Salary Details ---");
        e1.displayDetails();
        e2.displayDetails();

        sc.close();
    }
}
