package com.ems.service;

import com.ems.model.Employee;

import java.util.List;

public interface EmployeeServiceImpl {
    void addEmployee(Employee emp);
    List<Employee> getAllEmployees();
    List<Employee>searchEmployee(String keyword);
    void updateEmployee(Employee emp);
    void deleteEmployee(int id);
}
