package com.probaldeepsaikia.simple_restful_web_services.repositories;

import com.probaldeepsaikia.simple_restful_web_services.entities.Employee;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeCRUDRepository extends CrudRepository<Employee, Long> {
}
