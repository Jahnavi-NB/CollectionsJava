package com.crimsonlogic.employeemanagementsystem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class EmployeeManagement {
    private final ArrayList<Employee> employeeList;
    Scanner sc = new Scanner(System.in);
    public EmployeeManagement() {
        employeeList = new ArrayList<>();
    }

    // Handles menu selection
    public void processChoice(int choice) {
        switch (choice) {
            case 1:
                addEmployee();
                break;
            case 2:
                displayEmployees();
                break;
            case 3:
                searchEmployee();
                break;
            case 4:
                updateSalary();
                break;
            case 5:
                deleteEmployee();
                break;
            case 6:
                highestSalary();
                break;
            case 7:
                experiencedEmployees();
                break;
            case 8:
                sortBySalary(true);
                break;
            case 9:
                sortByName();
                break;
            case 10:
                averageSalary();
                break;
            case 11:
                System.out.println("Thank You...");
                System.exit(0);
            default:
                System.out.println("Invalid Choice...");
        }
    }

    // Add Employee
    public void addEmployee() {
        System.out.print("Enter Employee ID : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Department : ");
        String department = sc.nextLine();

        System.out.print("Enter Salary : ");
        double salary = sc.nextDouble();

        System.out.print("Enter Experience : ");
        int experience = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Email : ");
        String email = sc.nextLine();

        Employee emp = new Employee(id, name, department, salary, experience, email);
        employeeList.add(emp);

        System.out.println("Employee Added Successfully.");
    }

    // Display Employees
    public void displayEmployees() {
        if (employeeList.isEmpty()) {
            System.out.println("No Employees Found.");
            return;
        }

        for (Employee e : employeeList) {
            System.out.println(e);
        }
    }
    // Search Employee
    public void searchEmployee() {
        System.out.print("Enter Employee ID : ");
        int id = sc.nextInt();
        for (Employee e : employeeList) {
            if (e.getEmpId() == id) {
                System.out.println("Employee Found");
                System.out.println(e);
                return;
            }
        }
        System.out.println("Employee Not Found.");
    }
    // Update Salary
    public void updateSalary() {
        System.out.print("Enter Employee ID : ");
        int id = sc.nextInt();

        for (Employee e : employeeList) {
            if (e.getEmpId() == id) {
                System.out.print("Enter New Salary : ");
                double salary = sc.nextDouble();
                e.setSalary(salary);
                System.out.println("Salary Updated Successfully.");
                return;
            }
        }
        System.out.println("Employee Not Found.");
    }

    // Delete Employee
    public void deleteEmployee() {
        System.out.print("Enter Employee ID : ");
        int id = sc.nextInt();
        for (int i = 0; i < employeeList.size(); i++) {
            if (employeeList.get(i).getEmpId() == id) {
                employeeList.remove(i);
                System.out.println("Employee Deleted Successfully.");
                return;
            }
        }
        System.out.println("Employee Not Found.");
    }

    // Highest Salary Employee
    public void highestSalary() {
        if (employeeList.isEmpty()) {
            System.out.println("No Employees Found.");
            return;
        }
        Employee highest = employeeList.get(0);
        for (Employee e : employeeList) {
            if (e.getSalary() > highest.getSalary()) {
                highest = e;
            }
        }
        System.out.println("Highest Salary Employee");
        System.out.println(highest);
    }

    // Employees with Experience > 5
    public void experiencedEmployees() {
        boolean found = false;
        for (Employee e : employeeList) {
            if (e.getExperience() > 5) {
                System.out.println(e);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No Experienced Employees Found.");
        }
    }

    // Average Salary
    public void averageSalary() {
        if (employeeList.isEmpty()) {
            System.out.println("No Employees Found.");
            return;
        }
        double sum = 0;
        for (Employee e : employeeList) {
            sum += e.getSalary();
        }
        System.out.println("Average Salary : " + (sum / employeeList.size()));
    }

    // Sort By Salary
    public void sortBySalary(boolean ascending) {
        if (ascending) {
            Collections.sort(employeeList,
                    Comparator.comparingDouble(Employee::getSalary));
        } else {
            Collections.sort(employeeList,
                    Comparator.comparingDouble(Employee::getSalary).reversed());
        }
        System.out.println("Employees Sorted By Salary");
        displayEmployees();
    }
    // Sort Employees By Name
    public void sortByName() {
        if (employeeList.isEmpty()) {
            System.out.println("No Employees Found.");
            return;
        }
        Collections.sort(employeeList,
                Comparator.comparing(Employee::getName));
        System.out.println("Employees Sorted By Name:");
        displayEmployees();
    }
}