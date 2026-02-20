package com.probaldeepsaikia.simple_restful_web_services.services;

import com.probaldeepsaikia.simple_restful_web_services.entities.Employee;

import java.util.List;


public interface EmployeeService {


    Employee addEmployee(Employee employee);

    Employee updateEmployee(Employee employee);

    void deleteEmployee(long id);

    List<Employee> getAllEmployees();

    List<Employee> addFakeEmployees(int count);
}
