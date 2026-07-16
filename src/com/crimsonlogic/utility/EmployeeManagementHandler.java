package com.crimsonlogic.utility;

import com.crimsonlogic.employeeoperations.EmployeeManagementOperations;

import java.util.Scanner;

public class EmployeeManagementHandler {
    Scanner sc = new Scanner(System.in);
    EmployeeManagementOperations emp = new EmployeeManagementOperations();

    public void employeeManagementHandler() {

        int choice;

        do {

            System.out.println("\n========== Employee Management System ==========");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Salary");
            System.out.println("5. Delete Employee");
            System.out.println("6. Highest Salary Employee");
            System.out.println("7. Employees with Experience > 5 Years");
            System.out.println("8. Sort by Salary");
            System.out.println("9. Sort by Name");
            System.out.println("10. Average Salary");
            System.out.println("11. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    emp.addEmployee();
                    break;

                case 2:
                    emp.displayEmployee();
                    break;

                case 3:
                    emp.searchEmployee();
                    break;

                case 4:
                    emp.updateSal();
                    break;

                case 5:
                    emp.deleteEmployee();
                    break;

                case 6:
                    emp.highestSalaryEmployee();
                    break;

                case 7:
                    emp.experiencedEmployees();
                    break;

                case 8:
                    emp.sortBySalary();
                    break;

                case 9:
                    emp.sortByName();
                    break;

                case 10:
                    emp.averageSalary();
                    break;

                case 11:
                    System.out.println("Thank You... Visit Again!");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 11);
    }
}
