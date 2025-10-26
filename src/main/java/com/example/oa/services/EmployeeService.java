import com.example.oa.model.Employee;
import com.example.oa.repositories.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service layer for managing employees.
 * This service class provides CRUD operations for Employee entities.
 */
@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Autowired
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    /**
     * Finds all employees.
     * @return A list of all employees.
     */
    @Transactional(readOnly = true)
    public List<Employee> findAllEmployees() {
        return employeeRepository.findAll();
    }

    /**
     * Finds an employee by their ID.
     * @param id The ID of the employee to find.
     * @return An Optional containing the employee if found, or an empty Optional if not found.
     */
    @Transactional(readOnly = true)
    public Optional<Employee> findEmployeeById(Long id) {
        return employeeRepository.findById(id);
    }

    /**
     * Saves a new employee or updates an existing one.
     * @param employee The employee to save or update.
     * @return The saved or updated employee.
     */
    @Transactional
    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    /**
     * Deletes an employee by their ID.
     * @param id The ID of the employee to delete.
     */
    @Transactional
    public void deleteEmployeeById(Long id) {
        employeeRepository.deleteById(id);
    }
}
```

This code snippet defines a service layer class `EmployeeService` for managing employees in a Spring Boot application. The class uses `EmployeeRepository` to interact with the database using Spring Data JPA. It provides methods to find all employees, find an employee by ID, save or update an employee, and delete an employee by ID. The class is annotated with `@Service` to indicate that it is a service component in the Spring framework, and each method is annotated with `@Transactional` to handle transaction management.