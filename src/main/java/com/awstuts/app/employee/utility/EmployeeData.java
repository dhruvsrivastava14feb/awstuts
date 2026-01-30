package com.awstuts.app.employee.utility;

import com.awstuts.app.employee.entity.Employee;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class EmployeeData {

    List<Employee> employees= List.of(new Employee(1001L,"Ujjawal", "Srivastava","ujjawal04sept@gamil.com"),
            new Employee(1002,"Aditi","Bhalerao","aditi_b@citi.com"),
            new Employee(1003,"Rushikesh","Patil","rp12345@citi.com"),
            new Employee(1004,"Nikhil","Kumar","nk12346@citi.com"),
            new Employee(1005,"Arshee","Mathur","am12347@citi.com"),
            new Employee(1006,"Aanchal","Yadav","ay123458@citi.com"),
            new Employee(1007,"Khursheed","Ahmed","ak00047@citi.com"),
            new Employee(1008,"Gaurav","Walke","gw00048@citi.com")
    );

    public List<Employee> getallEmployees() {
        return employees;
    }

    public Employee getEmployeeById(Long id) {
        for (Employee emp : employees) {
            if (emp.getId()==id) {
                return emp;
            }
        }
        return null;
    }
}
