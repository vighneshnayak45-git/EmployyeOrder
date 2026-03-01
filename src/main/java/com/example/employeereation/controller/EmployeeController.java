package com.example.employeereation.controller;

import com.example.employeereation.entity.Department;
import com.example.employeereation.entity.Employee;
import com.example.employeereation.repository.DepartmentRepository;
import com.example.employeereation.repository.EmployeeRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@AllArgsConstructor
@Slf4j
public class EmployeeController {

    //insted @slf4j
//    private static final Logger logger = LoggerFactory.getLogger(EmployeeController.class);

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;


//    instead @AllArgsConstructor
//    public EmployeeController(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository) {
//        this.employeeRepository = employeeRepository;
//        this.departmentRepository = departmentRepository;
//    }


    @GetMapping
    public List<Employee> getAllEmployees() {
        log.info("Fetching all employees");
        return employeeRepository.findAll();
    }

    @PostMapping("/{departmentId}")
    public Employee createEmployee(@RequestBody Employee employee ,
                                   @PathVariable Long departmentId)
    {
        log.info("creating employee {} in department {}", employee.getName(),departmentId);

        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found"));

           employee.setDepartment(department);

           return  employeeRepository.save(employee);




    }


//    // CREATE
//    @PostMapping
//    public ResponseEntity<Response<Employee>> createEmployee(
//            @RequestBody Employee employee) {
//
//        log.trace("Creating new employee");
//        log.debug("Employee request: {}", employee);
//
//        Long departmentId = employee.getDepartment().getId();
//
//        Department department = departmentRepository.findById(departmentId)
//                .orElseThrow(() -> {
//                    log.error("Department not found for employee creation ID {}", departmentId);
//                    return new ResourceNotFoundException(
//                            "Department not found with id " + departmentId);
//                });
//
//        employee.setDepartment(department);
//
//        Employee saved = employeeRepository.save(employee);
//
//        log.info("Employee created with ID {}", saved.getId());
//
//        return ResponseEntity.status(HttpStatus.CREATED)
//                .body(new Response<>(201,
//                        "Employee created successfully",
//                        saved));
//    }
//
//    // GET ALL
//    @GetMapping
//    public ResponseEntity<Response<List<Employee>>> getAllEmployees() {
//
//        log.trace("Fetching all employees");
//
//        List<Employee> employees = employeeRepository.findAll();
//
//        log.info("Total employees fetched: {}", employees.size());
//
//        return ResponseEntity.ok(
//                new Response<>(200,
//                        "Employees fetched successfully",
//                        employees));
//    }
//
//    // GET BY ID
//    @GetMapping("/{id}")
//    public ResponseEntity<Response<Employee>> getEmployeeById(
//            @PathVariable Long id) {
//
//        log.debug("Fetching employee ID {}", id);
//
//        Employee employee = employeeRepository.findById(id)
//                .orElseThrow(() -> {
//                    log.error("Employee not found ID {}", id);
//                    return new ResourceNotFoundException(
//                            "Employee not found with id " + id);
//                });
//
//        return ResponseEntity.ok(
//                new Response<>(200,
//                        "Employee fetched successfully",
//                        employee));
//    }
//
//    // UPDATE
//    @PutMapping("/{id}")
//    public ResponseEntity<Response<Employee>> updateEmployee(
//            @PathVariable Long id,
//            @RequestBody Employee updatedEmployee) {
//
//        log.trace("Updating employee ID {}", id);
//
//        Employee employee = employeeRepository.findById(id)
//                .orElseThrow(() ->
//                        new ResourceNotFoundException(
//                                "Employee not found with id " + id));
//
//        employee.setName(updatedEmployee.getName());
//        employee.setEmail(updatedEmployee.getEmail());
//
//        Employee saved = employeeRepository.save(employee);
//
//        log.info("Employee updated successfully ID {}", id);
//
//        return ResponseEntity.ok(
//                new Response<>(200,
//                        "Employee updated successfully",
//                        saved));
//    }
//
//    // DELETE
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Response<Void>> deleteEmployee(
//            @PathVariable Long id) {
//
//        log.trace("Deleting employee ID {}", id);
//
//        Employee employee = employeeRepository.findById(id)
//                .orElseThrow(() ->
//                        new ResourceNotFoundException(
//                                "Employee not found with id " + id));
//
//        employeeRepository.delete(employee);
//
//        log.info("Employee deleted successfully ID {}", id);
//
//        return ResponseEntity.ok(
//                new Response<>(200,
//                        "Employee deleted successfully",
//                        null));
//    }


}
