
package com.ankur.FlightOperations.Service;

import com.ankur.FlightOperations.DAO.EmployeeDAO;
import com.ankur.FlightOperations.Entity.Employee;
import java.util.List;
public class EmployeeService {
    private final EmployeeDAO employeeDAO = new EmployeeDAO();
    public Employee getEmployeeById(Long id) {
        if (id == null) {
            System.out.println("Employee ID is required!");
            return null;
        }
        return employeeDAO.getEmployeeById(id);
    }
    public List<Employee> getAllEmployees() {
        return employeeDAO.getAllEmployees();
    }
}
