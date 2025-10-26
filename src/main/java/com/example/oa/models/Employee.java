import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

import org.springframework.stereotype.Component;

/**
 * Employee entity class represents the employee data model.
 * This class is mapped to the 'employees' table in the MySQL database.
 */
@Entity
@Table(name = "employees")
@Component
public class Employee {

    // Employee ID, the primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Employee first name
    @NotBlank(message = "First name is mandatory")
    @Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
    private String firstName;

    // Employee last name
    @NotBlank(message = "Last name is mandatory")
    @Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters")
    private String lastName;

    // Employee email address
    @NotBlank(message = "Email is mandatory")
    @Email(message = "Email should be valid")
    private String email;

    // Employee department
    @NotBlank(message = "Department is mandatory")
    private String department;

    // Employee position
    @NotBlank(message = "Position is mandatory")
    private String position;

    // Default constructor
    public Employee() {
    }

    // Constructor with all fields
    public Employee(String firstName, String lastName, String email, String department, String position) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.department = department;
        this.position = position;
    }

    // Getters and setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    // Override the toString() method for debugging purposes
    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", department='" + department + '\'' +
                ", position='" + position + '\'' +
                '}';
    }
}
```

This code defines an `Employee` class that is mapped to a MySQL database table named `employees` using Spring Data JPA annotations. The class contains fields for the employee's first name, last name, email, department, and position, along with the necessary getters and setters, a default constructor, and a constructor with all fields. It also includes validation annotations to ensure data integrity. The `@Component` annotation is used to declare the class as a Spring component, which is a common practice in Spring applications.