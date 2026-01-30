package com.awstuts.app.employee.service.impl;

import com.awstuts.app.employee.entity.Employee;
import com.awstuts.app.employee.service.EmployeeService;
import com.awstuts.app.employee.utility.EmployeeData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.swing.text.Utilities;
import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    EmployeeData employeeData;
    @Override
    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList<>();
        employees= employeeData.getallEmployees();

        return employees;
    }

    @Override
    public Employee getEmployeeById(Long id) {
        Employee employee= employeeData.getEmployeeById(id);
        return employee;
    }

    @Override
    public Employee createEmployee(Employee employee) {
        return null;
    }

    @Override
    public Employee updateEmployee(Long id, Employee employee) {
        return null;
    }

    @Override
    public void deleteEmployee(Long id) {

    }
}
