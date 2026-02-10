package com.ems.service;

import com.ems.exception.DuplicateEmployeeException;
import com.ems.exception.EmployeeNotFoundException;
import com.ems.model.Employee;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EmployeeService implements EmployeeServiceImpl {
private Map<Integer, Employee> employeeDB=new HashMap<>();

    @Override
    public void addEmployee(Employee emp) {
        if (employeeDB.containsKey(emp.getEmployeeId()))
        {
            throw new DuplicateEmployeeException("Employee ID already exists!");
        }
        employeeDB.put(emp.getEmployeeId(),emp);
    }
    @Override
    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employeeDB.values());
    }

    @Override
    public List<Employee> searchEmployee(String keyword) {
        List<Employee> result = new ArrayList<>();
        String key = keyword.toLowerCase();
        for (Employee e : employeeDB.values()) {
            boolean matchId = (e.getEmployeeId() + "").contains(key);
            boolean matchName = e.getName().toLowerCase().contains(key);
            boolean matchDept = e.getDepartment().toLowerCase().contains(key);
            if (matchId || matchName || matchDept) {
                result.add(e);
            }
        }
    return result;
    }

    @Override
    public void updateEmployee(Employee emp) {
        if (!employeeDB.containsKey(emp.getEmployeeId())) {
            throw new EmployeeNotFoundException("Employee Not Found!");
        }
        employeeDB.put(emp.getEmployeeId(), emp);

    }

    @Override
    public void deleteEmployee(int id) {
        if (!employeeDB.containsKey(id)) {
            throw new EmployeeNotFoundException("Employee Not Found!");
        }
        employeeDB.remove(id);
    }


}
