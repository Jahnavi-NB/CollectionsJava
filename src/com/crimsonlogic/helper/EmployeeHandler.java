package com.crimsonlogic.helper;

import com.crimsonlogic.employeemanagementsystem.EmployeeManagement;

import java.util.Scanner;

public class EmployeeHandler {

    private EmployeeManagement management;
    private Scanner sc;

    public EmployeeHandler() {
        management = new EmployeeManagement();
        sc = new Scanner(System.in);
    }

    public void start() {

        while(true) {

            displayMenu();

            int choice = sc.nextInt();

            management.processChoice(choice);
        }
    }

    public void displayMenu() {

        System.out.println("1. Add Employee");
        System.out.println("2. Display Employees");
        System.out.println("3. Search Employee");
        System.out.println("4. Update Salary");
        System.out.println("5. Delete Employee");
        System.out.println("6. Highest Salary Employee");
        System.out.println("7. Experience > 5 Years");
        System.out.println("8. Sort By Salary");
        System.out.println("9. Sort By Name");
        System.out.println("10. Average Salary");
        System.out.println("11. Exit");
        System.out.print("Enter Choice: ");
    }
}