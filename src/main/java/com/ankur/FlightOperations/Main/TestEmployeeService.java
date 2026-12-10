
package com.ankur.FlightOperations.Main;

import com.ankur.FlightOperations.Entity.Employee;
import com.ankur.FlightOperations.Service.EmployeeService;
import com.ankur.Util.HibernateUtil;

import java.util.List;
import java.util.Scanner;

public class TestEmployeeService {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeService employeeService = new EmployeeService();

        try {
            System.out.println("===== ALL EMPLOYEES =====");

            List<Employee> employees =
                    employeeService.getAllEmployees();

            if (employees.isEmpty()) {
                System.out.println("No employees found!");
                return;
            }

            for (Employee employee : employees) {
                System.out.println(
                        "Employee ID: " + employee.getEmployeeId() +
                                ", Name: " + employee.getName() +
                                ", Email: " + employee.getEmail()
                );
            }

            System.out.print("\nEnter Employee ID to view details: ");
            Long employeeId = sc.nextLong();

            Employee employee =
                    employeeService.getEmployeeById(employeeId);

            if (employee != null) {

                System.out.println("\n===== EMPLOYEE DETAILS =====");
                System.out.println("ID: " + employee.getEmployeeId());
                System.out.println("Name: " + employee.getName());
                System.out.println("Email: " + employee.getEmail());

            } else {
                System.out.println("Employee not found!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());

        } finally {

            HibernateUtil.getEntityManagerFactory().close();
        }
    }
}
