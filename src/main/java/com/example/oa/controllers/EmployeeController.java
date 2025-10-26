import com.example.oa.models.Employee;
import com.example.oa.services.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * EmployeeController is responsible for handling requests related to employee management.
 */
@Controller
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    @Autowired
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    /**
     * Display a list of all employees.
     *
     * @param model The model object to add attributes to the view.
     * @return The name of the view to render.
     */
    @GetMapping
    public String listEmployees(Model model) {
        List<Employee> employees = employeeService.findAll();
        model.addAttribute("employees", employees);
        return "employees/list";
    }

    /**
     * Display the form for creating a new employee.
     *
     * @param model The model object to add attributes to the view.
     * @return The name of the view to render.
     */
    @GetMapping("/new")
    public String createEmployeeForm(Model model) {
        Employee employee = new Employee();
        model.addAttribute("employee", employee);
        return "employees/createOrUpdate";
    }

    /**
     * Save a new employee or update an existing one.
     *
     * @param employee The employee to save or update.
     * @return The redirect URL to the employee list.
     */
    @PostMapping
    public String saveEmployee(@Valid Employee employee) {
        employeeService.save(employee);
        return "redirect:/employees";
    }

    /**
     * Display the form for updating an existing employee.
     *
     * @param id      The ID of the employee to update.
     * @param model   The model object to add attributes to the view.
     * @return The name of the view to render.
     */
    @GetMapping("/{id}/edit")
    public String editEmployeeForm(@PathVariable Long id, Model model) {
        Employee employee = employeeService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid employee Id:" + id));
        model.addAttribute("employee", employee);
        return "employees/createOrUpdate";
    }

    /**
     * Update an existing employee.
     *
     * @param id      The ID of the employee to update.
     * @param employee The updated employee information.
     * @return The redirect URL to the employee list.
     */
    @PostMapping("/{id}")
    public String updateEmployee(@PathVariable Long id, @Valid Employee employee) {
        employeeService.update(id, employee);
        return "redirect:/employees";
    }

    /**
     * Delete an existing employee.
     *
     * @param id The ID of the employee to delete.
     * @return The redirect URL to the employee list.
     */
    @GetMapping("/{id}/delete")
    public String deleteEmployee(@PathVariable Long id) {
        employeeService.deleteById(id);
        return "redirect:/employees";
    }
}
```

In this code, the `EmployeeController` class provides a basic implementation of CRUD operations for managing employees within a Spring Boot application. This class uses `EmployeeService` to handle the business logic. Note that this code assumes that the service and repository layers, as well as the Thymeleaf templates, are properly set up. Additionally, error handling and validation messages are not detailed here but should be implemented according to the specific requirements of the application.