package com.probaldeepsaikia.simple_restful_web_services.endpoints;

import com.probaldeepsaikia.simple_restful_web_services.entities.Employee;
import com.probaldeepsaikia.simple_restful_web_services.exceptions.ResourceNotFoundException;
import com.probaldeepsaikia.simple_restful_web_services.services.EmployeeService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
@Validated
public class EmployeeRestController {

    @Autowired
    private EmployeeService employeeService;

    /**
     * Get all employees
     *
     * @return List of all employees with HTTP 200 OK
     */
    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {
        List<Employee> employees = employeeService.getAllEmployees();
        return ResponseEntity.ok(employees);
    }

    /**
     * Get employee by ID
     *
     * @param id Employee ID (must be positive)
     * @return Employee with HTTP 200 OK or 404 Not Found
     */
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable @Min(value = 1, message = "ID must be positive") int id) {
        Employee employee = employeeService.getAllEmployees().stream()
                .filter(e -> e.getEmployee_id() == id)
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Employee", "id", id));
        return ResponseEntity.ok(employee);
    }

    /**
     * Create a new employee
     *
     * @param employee Employee object (validated)
     * @return Created employee with HTTP 201 Created
     */
    @PostMapping
    public ResponseEntity<Employee> addEmployee(@Valid @RequestBody Employee employee) {
        Employee createdEmployee = employeeService.addEmployee(employee);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdEmployee);
    }

    /**
     * Delete employee by ID
     *
     * @param id Employee ID (must be positive)
     * @return HTTP 204 No Content on success
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable @Min(value = 1, message = "ID must be positive") int id) {
        // Verify employee exists before deleting
        getEmployeeById(id);
        employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Update employee (full update)
     *
     * @param id       Employee ID (must be positive)
     * @param employee Employee object with updated data (validated)
     * @return Updated employee with HTTP 200 OK
     */
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(
            @PathVariable @Min(value = 1, message = "ID must be positive") int id,
            @Valid @RequestBody Employee employee) {

        // Verify employee exists before updating
        getEmployeeById(id);

        employee.setEmployee_id(id); // Ensure correct ID
        Employee updatedEmployee = employeeService.updateEmployee(employee);
        return ResponseEntity.ok(updatedEmployee);
    }

    /**
     * Partial update employee (PATCH)
     *
     * @param id      Employee ID (must be positive)
     * @param updates Map containing fields to update
     * @return Updated employee with HTTP 200 OK
     */
    @PatchMapping("/{id}")
    public ResponseEntity<Employee> partialUpdateEmployee(
            @PathVariable @Min(value = 1, message = "ID must be positive") int id,
            @RequestBody Employee updates) {

        // Verify employee exists
        Employee existingEmployee = employeeService.getAllEmployees().stream()
                .filter(e -> e.getEmployee_id() == id)
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Employee", "id", id));

        // Apply partial updates
        if (updates.getFirst_name() != null && !updates.getFirst_name().isBlank()) {
            existingEmployee.setFirst_name(updates.getFirst_name());
        }
        if (updates.getLast_name() != null && !updates.getLast_name().isBlank()) {
            existingEmployee.setLast_name(updates.getLast_name());
        }
        if (updates.getTitle() != null && !updates.getTitle().isBlank()) {
            existingEmployee.setTitle(updates.getTitle());
        }
        if (updates.getEmail() != null && !updates.getEmail().isBlank()) {
            existingEmployee.setEmail(updates.getEmail());
        }

        Employee updatedEmployee = employeeService.updateEmployee(existingEmployee);
        return ResponseEntity.ok(updatedEmployee);
    }

    /**
     * Generate and add fake employees (for testing/development)
     *
     * @param count Number of fake employees to generate (default: 1000)
     * @return HTTP 201 Created with success message
     */
    @GetMapping("/faker/generate")
    public ResponseEntity<List<Employee>> generateFakeEmployees(
            @RequestParam(value = "count", defaultValue = "1000") @Min(value = 1, message = "Count must be positive") int count) {
        employeeService.addFakeEmployees(count);
        List<Employee> fakeEmployees = employeeService.getAllEmployees();
        return ResponseEntity.ok(fakeEmployees);
    }
}