package org.example;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Array_number1 task1 = new Array_number1(Integer.parseInt(args[0]));
        System.out.println("Task 1");
        task1.printArray();
        System.out.println("Max absolute value: " + task1.getAbsoluteMax());

        ArrayList_number2 task2 = new ArrayList_number2(Integer.parseInt(args[0]));
        System.out.println("Task 2 before sorting");
        task2.printArrayList();
        task2.mergeSort();
        System.out.println("Task 2 after sorting");
        task2.printArrayList();

        System.out.println("Task 3");
        List<Employee> employees = Employee.initEmployee();
        List<Employee> employeesOver30 = employees.stream().
                filter(employee -> employee.getAge() > 30)
                .toList();
        System.out.println("Сотрудники старше 30");
        employeesOver30.forEach(System.out::println);

        System.out.println("Task 4");
        try{
            String ip = IpFetcher_number4.fetchPublicIp();
            System.out.println(ip);
        } catch (Exception e){
            System.err.println("Ошибка при получении IP-адреса:");
            e.printStackTrace();
        }
        System.out.println("Task 5");
        CountdownTimer_number5 timer = new CountdownTimer_number5(5);
        timer.start();
    }
}