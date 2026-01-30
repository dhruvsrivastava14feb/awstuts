package com.awstuts.app.employee.service;

import com.awstuts.app.employee.entity.Employee;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface EmployeeService {
    public List<Employee> getAllEmployees();

    public Employee getEmployeeById(Long id);

    public Employee createEmployee(Employee employee);

    public Employee updateEmployee(Long id, Employee employee);

    public void deleteEmployee(Long id);
}
