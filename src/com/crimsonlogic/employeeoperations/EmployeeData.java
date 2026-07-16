package com.crimsonlogic.employeeoperations;

public class EmployeeData {

    private int empId;
    private String name;
    private String dept;
    private double sal;
    private int experience;
    private String email;

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public double getSal() {
        return sal;
    }

    public void setSal(double sal) {
        this.sal = sal;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public EmployeeData() {
    }

    @Override
    public String toString() {
        return "EmployeeData{" + "empId=" + empId + ", name='" + name + '\'' + ", dept='" + dept + '\'' + ", sal=" + sal + ", experience=" + experience + ", email='" + email + '\'' + '}';
    }
}
