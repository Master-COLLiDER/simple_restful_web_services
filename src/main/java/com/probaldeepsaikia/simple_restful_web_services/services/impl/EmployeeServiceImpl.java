package com.probaldeepsaikia.simple_restful_web_services.services.impl;

import com.probaldeepsaikia.simple_restful_web_services.entities.Employee;
import com.probaldeepsaikia.simple_restful_web_services.repositories.EmployeeCRUDRepository;
import com.probaldeepsaikia.simple_restful_web_services.services.EmployeeService;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import net.datafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @PersistenceContext
    private EntityManager entityManager;

    @Autowired
    private EmployeeCRUDRepository employeeCRUDRepository;

    /**
     * @param employee to be added
     * @return employee
     */
    @Override
    public Employee addEmployee(Employee employee) {
        return employeeCRUDRepository.save(employee);
    }

    /**
     * @param employee to be updated
     * @return employee
     */
    @Override
    public Employee updateEmployee(Employee employee) {
        return employeeCRUDRepository.save(employee);
    }

    /**
     * @param id of the employee to be deleted
     * @return employee
     */
    @Override
    public void deleteEmployee(long id) {
        employeeCRUDRepository.deleteById(id);
    }

    /**
     * @return List of employees
     */
    @Override
    public List<Employee> getAllEmployees() {
        return (List<Employee>) employeeCRUDRepository.findAll();
    }

    /**
     * Generates and adds fake employees to the database
     * @param count number of fake employees to generate
     */
    @Override
    @Transactional
    public List<Employee> addFakeEmployees(int count) {

        Faker faker = new Faker();
        int batchSize = 100;

        List<Employee> result = new ArrayList<>();

        for (int i = 0; i < count; i++) {

            Employee employee = new Employee();
            employee.setFirst_name(faker.name().firstName());
            employee.setLast_name(faker.name().lastName());
            employee.setTitle(faker.job().title());
            employee.setEmail(faker.internet().emailAddress());

            entityManager.persist(employee);
            result.add(employee);

            if (i > 0 && i % batchSize == 0) {
                entityManager.flush();
                entityManager.clear();
            }
        }

        entityManager.flush();
        entityManager.clear();

        return result;
    }
}
