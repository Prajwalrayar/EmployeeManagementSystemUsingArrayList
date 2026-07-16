package com.crimsonlogic.employeeoperations;

import com.crimsonlogic.exceptions.EmployeeNotFoundException;

import java.util.ArrayList;
import java.util.Scanner;

public class EmployeeManagementOperations {

    ArrayList<EmployeeData> empOp = new ArrayList<>();
    Scanner sc = new Scanner(System.in);
    public void addEmployee(){
        System.out.println("Enter how many number of Employees you want to add: ");
        int n = sc.nextInt();
        for(int i=0;i<n;i++) {
            EmployeeData empData = new EmployeeData();
            System.out.println("Enter Employee Id: ");
            empData.setEmpId(sc.nextInt());
            System.out.println("Enter Employee name: ");
            empData.setName(sc.next());
            System.out.println("Enter department name: ");
            empData.setDept(sc.next());
            System.out.println("Enter Employee Salary: ");
            empData.setSal(sc.nextDouble());
            System.out.println("Enter Experience of Employee: ");
            empData.setExperience(sc.nextInt());
            System.out.println("Enter Employee email Id: ");
            empData.setEmail(sc.next());
            empOp.add(empData);
        }
    }

    public void displayEmployee(){
        if(empOp.isEmpty()){
            System.out.println("No employees Found");
            return;
        }

        for(EmployeeData e : empOp){
            System.out.println(e);
        }
    }

    public void searchEmployee(){
        System.out.println("Enter name of the employee you want to search: ");
        String name = sc.next();

        boolean found = false;

        try {
            for (EmployeeData e : empOp) {
                if (e.getName().equalsIgnoreCase(name)) {
                    System.out.println("Employee Found...");
                    System.out.println(e);
                    found = true;
                    break;
                }
            }
            if (!found) {
                throw new EmployeeNotFoundException("Employee not found with name: " + name);
            }
        }catch (EmployeeNotFoundException e){
            System.out.println(e.getMessage());
        }
    }

    public void updateSal(){
        System.out.print("Enter Employee ID : ");
        int id = sc.nextInt();

        boolean found = false;

        try {
            for (EmployeeData e : empOp) {
                if (e.getEmpId() == id) {
                    System.out.print("Enter New Salary : ");
                    e.setSal(sc.nextDouble());
                    System.out.println("Salary Updated Successfully.");
                    found = true;
                    break;
                }
            }
            if (!found) {
                throw new EmployeeNotFoundException("Employee with ID " + id + " not found.");
            }
        } catch (EmployeeNotFoundException ex) {

            System.out.println(ex.getMessage());
        }
    }

    public void deleteEmployee() {
        System.out.print("Enter Employee ID : ");
        int id = sc.nextInt();
        boolean found = false;
        try {
            for (int i = 0; i < empOp.size(); i++) {
                if (empOp.get(i).getEmpId() == id) {
                    empOp.remove(i);
                    System.out.println("Employee Deleted Successfully.");
                    found = true;
                    break;
                }
            }
            if (!found) {
                throw new EmployeeNotFoundException("Employee ID " + id + " not found.");
            }
        } catch (EmployeeNotFoundException ex) {
            System.out.println(ex.getMessage());
        }
    }

    public void highestSalaryEmployee() {

        if (empOp.isEmpty()) {
            System.out.println("Please enter Emplyoee Data");
            return;
        }

        EmployeeData highest = empOp.get(0);
        for (EmployeeData e : empOp) {
            if (e.getSal() > highest.getSal()) {
                highest = e;
            }
        }
        System.out.println(highest + " has highest Salary");
    }

    public void experiencedEmployees() {
        boolean found = false;
        for (EmployeeData e : empOp) {
            if (e.getExperience() > 5) {
                System.out.println(e);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No Employees have experience greater than 5 years.");
        }
    }

    public void sortBySalary() {
        for (int i = 0; i < empOp.size() - 1; i++) {
            for (int j = i + 1; j < empOp.size(); j++) {
                if (empOp.get(i).getSal() > empOp.get(j).getSal()) {
                    EmployeeData temp = empOp.get(i);
                    empOp.set(i, empOp.get(j));
                    empOp.set(j, temp);
                }
            }
        }
        System.out.println("Employees Sorted By Salary Successfully.");
        displayEmployee();
    }

    public void sortByName() {
        for (int i = 0; i < empOp.size() - 1; i++) {
            for (int j = i + 1; j < empOp.size(); j++) {
                if (empOp.get(i).getName().compareToIgnoreCase(empOp.get(j).getName()) > 0) {
                    EmployeeData temp = empOp.get(i);
                    empOp.set(i, empOp.get(j));
                    empOp.set(j, temp);
                }
            }
        }

        System.out.println("Employees Sorted By Name Successfully.");
        displayEmployee();
    }

    public void averageSalary() {
        if (empOp.isEmpty()) {
            System.out.println("No Employees Found.");
            return;
        }
        double total = 0;
        for (EmployeeData e : empOp) {
            total += e.getSal();
        }
        double average = total / empOp.size();
        System.out.println("Average Salary : " + average);
    }
}
