// src/org/example/EmployeeBook.java
package org.example;

/**
 * Конкретная реализация системы учёта сотрудников.
 * Хранит сотрудников в массиве фиксированного размера.
 */
public class EmployeeBook implements EmployeeService {

    private final Employee[] employees;
    private int size;

    public EmployeeBook(int capacity) {
        this.employees = new Employee[capacity];
        this.size = 0;
    }

    @Override
    public void addEmployee(String fullName, int department, double salary) {
        if (size >= employees.length) {
            throw new IllegalStateException("Невозможно добавить сотрудника: книга заполнена.");
        }
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = new Employee(fullName, department, salary);
                size++;
                System.out.println("Добавлен: " + employees[i]);
                return;
            }
        }
    }

    @Override
    public void removeEmployee(String fullName) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] != null && employees[i].getFullName().equals(fullName)) {
                System.out.println("Удалён: " + employees[i]);
                employees[i] = null;
                size--;
                return;
            }
        }
        System.out.println("Сотрудник не найден: " + fullName);
    }

    @Override
    public void removeEmployee(int id) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] != null && employees[i].getId() == id) {
                System.out.println("Удалён: " + employees[i]);
                employees[i] = null;
                size--;
                return;
            }
        }
        System.out.println("Сотрудник с ID " + id + " не найден.");
    }

    @Override
    public void updateSalary(String fullName, double newSalary) {
        Employee employee = findEmployee(fullName);
        if (employee != null) {
            employee.setSalary(newSalary);
            System.out.println("Зарплата изменена: " + employee);
        } else {
            System.out.println("Сотрудник не найден: " + fullName);
        }
    }

    @Override
    public void updateDepartment(String fullName, int newDepartment) {
        Employee employee = findEmployee(fullName);
        if (employee != null) {
            employee.setDepartment(newDepartment);
            System.out.println("Отдел изменён: " + employee);
        } else {
            System.out.println("Сотрудник не найден: " + fullName);
        }
    }

    @Override
    public void printAllEmployees() {
        System.out.println("\n=== Все сотрудники ===");
        for (Employee e : employees) {
            if (e != null) {
                System.out.println(e);
            }
        }
    }

    @Override
    public void printEmployeesByDepartment() {
        System.out.println("\n=== Сотрудники по отделам ===");
        for (int dept = 1; dept <= 5; dept++) {
            boolean printed = false;
            for (Employee e : employees) {
                if (e != null && e.getDepartment() == dept) {
                    if (!printed) {
                        System.out.println("\nОтдел " + dept + ":");
                        printed = true;
                    }
                    System.out.println("  " + e.getFullName() + " (ID: " + e.getId() + ")");
                }
            }
            if (!printed) {
                System.out.println("\nОтдел " + dept + ": пуст");
            }
        }
    }

    @Override
    public double getTotalSalary() {
        double total = 0;
        for (Employee e : employees) {
            if (e != null) {
                total += e.getSalary();
            }
        }
        return total;
    }

    @Override
    public Employee findEmployeeWithMinSalary() {
        Employee min = null;
        for (Employee e : employees) {
            if (e != null && (min == null || e.getSalary() < min.getSalary())) {
                min = e;
            }
        }
        return min;
    }

    @Override
    public Employee findEmployeeWithMaxSalary() {
        Employee max = null;
        for (Employee e : employees) {
            if (e != null && (max == null || e.getSalary() > max.getSalary())) {
                max = e;
            }
        }
        return max;
    }

    // Вспомогательные методы
    private Employee findEmployee(String fullName) {
        for (Employee e : employees) {
            if (e != null && e.getFullName().equals(fullName)) {
                return e;
            }
        }
        return null;
    }

    public int getSize() {
        return size;
    }

    public int getCapacity() {
        return employees.length;
    }
}