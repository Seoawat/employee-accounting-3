// src/org/example/EmployeeService.java
package org.example;

/**
 * Интерфейс для управления сотрудниками.
 * Определяет основные операции, которые должна поддерживать система учёта.
 */
public interface EmployeeService {

    // Добавление
    void addEmployee(String fullName, int department, double salary);

    // Удаление
    void removeEmployee(String fullName);
    void removeEmployee(int id);

    // Изменение
    void updateSalary(String fullName, double newSalary);
    void updateDepartment(String fullName, int newDepartment);

    // Поиск и вывод
    void printAllEmployees();
    void printEmployeesByDepartment();

    // Статистика
    double getTotalSalary();
    Employee findEmployeeWithMinSalary();
    Employee findEmployeeWithMaxSalary();
}