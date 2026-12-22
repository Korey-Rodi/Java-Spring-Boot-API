package com.example.demo.dao;

import org.springframework.stereotype.Repository;

import com.example.demo.model.Employee;
import com.example.demo.model.Employees;

@Repository
public class EmployeeDAO {

    private final Employees employees = new Employees();

    public EmployeeDAO(){
        employees.getEmployees().add(new Employee(1,"Korey","Rodi"));
        employees.getEmployees().add(new Employee(2,"Grace","Hagan"));
        employees.getEmployees().add(new Employee(3,"Colin","Burns"));
    }



    // SAMPLE CODE BELOW


    // Returns all employees
    public Employees getAllEmployees() {
        return employees;
    }

    // Finds an employee using the employee ID
    public Employee getEmployeeById(Integer id) {

        // Searches the employee list for the specified ID
        return employees.getEmployees()
                .stream()
                .filter(employee -> employee.getEmployeeID().equals(id))
                .findFirst()
                .orElse(null);
    }

    // Adds a new employee to the list
    public void addEmployee(Employee employee) {
        employees.getEmployees().add(employee);
    }
}
