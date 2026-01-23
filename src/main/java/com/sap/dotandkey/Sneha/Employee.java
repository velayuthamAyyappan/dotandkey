package com.sap.dotandkey.Sneha;

public class Employee {
    private Integer age;

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    private String name;
    private double salary;
    private String department;

    public Employee(Integer age, String name, double salary, String department){
        this.age = age;
        this.name= name;
        this.salary = salary;
        this.department = department;
    }

}
