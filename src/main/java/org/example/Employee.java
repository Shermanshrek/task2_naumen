package org.example;

import java.util.ArrayList;
import java.util.List;

// Отфильтровать сотрудников, оставив только тех, кто старше 30 лет

public class Employee {
    private String fullName;
    private int age;
    private String department;
    private double salary;

    public Employee(String fullName, int age, String department, double salary) {
        this.fullName = fullName;
        this.age = age;
        this.department = department;
        this.salary = salary;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public static List<Employee> initEmployee() {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Иванов Иван Иванович", 25, "IT", 80000.0));
        employees.add(new Employee("Петрова Анна Сергеевна", 32, "HR", 65000.0));
        employees.add(new Employee("Сидоров Пётр Николаевич", 45, "IT", 120000.0));
        employees.add(new Employee("Кузнецова Мария Андреевна", 29, "Finance", 70000.0));
        employees.add(new Employee("Смирнов Алексей Валерьевич", 35, "IT", 95000.0));
        return employees;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "fullName = '" + fullName + '\'' +
                ", age = " + age +
                ", department = '" + department + '\'' +
                ", salary = " + salary +
                '}';
    }
}
