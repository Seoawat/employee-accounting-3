// src/org/example/Main.java
package org.example;

public class Main {
    public static void main(String[] args) {
        // Теперь работаем через интерфейс
        EmployeeService book = new EmployeeBook(10);

        // Добавляем
        book.addEmployee("Иван Иванов", 1, 80000);
        book.addEmployee("Петр Петров", 2, 90000);
        book.addEmployee("Анна Смирнова", 1, 75000);

        // Используем функционал
        book.printAllEmployees();
        System.out.println("Сумма затрат: " + book.getTotalSalary());

        book.updateSalary("Иван Иванов", 85000);
        book.updateDepartment("Иван Иванов", 3);

        book.printEmployeesByDepartment();

        System.out.println("Мин. зарплата: " + book.findEmployeeWithMinSalary());
    }
}