package com.example.employeereation.controller;

import com.example.employeereation.entity.Department;
import com.example.employeereation.exception.ResourceNotFoundException;
import com.example.employeereation.repository.DepartmentRepository;
import com.example.employeereation.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    private static final Logger logger = LoggerFactory.getLogger(DepartmentController.class);

    private final DepartmentRepository departmentRepository;


    public DepartmentController(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

//    @PostMapping
//    public Department createDepartment(@RequestBody Department department)
//    {
//        logger.info("Creating Department : {}",department.getDepartmentName());
//        return departmentRepository.save(department);
//    }


    @PostMapping
    public ResponseEntity<Response<Department>> createDepartment(@RequestBody Department department) {

        logger.trace("Entered createDepartment method");
        logger.debug("Request body: {}", department);

        if (department.getDepartmentName() == null ||
                department.getDepartmentName().isBlank()) {
            throw new IllegalArgumentException("Department name cannot be empty");
        }

        Department saved = departmentRepository.save(department);

        // for this ResponseEntity<Response<Department>>
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new Response<>(HttpStatus.CREATED.value(),
                        "Department Created Succesffully",saved));

//        return ResponseEntity.status(HttpStatus.CREATED)
//                .body(saved);


    }


//    @GetMapping
//    public List<Department> getAllDepartments() {
//
//        logger.info("Fetching all department");
//        return departmentRepository.findAll();
//
//    }


    @GetMapping
    public ResponseEntity<?> getAllDepartments() {
        logger.trace("Fetching all departments");

        List<Department> departments = departmentRepository.findAll();

        logger.info("Total departments fetched: {}", departments.size());

        return ResponseEntity.status(HttpStatus.OK)
                .body(departments);

//        ResponseEntity<Response<List<Department>>>

//        return ResponseEntity.status(HttpStatus.OK)
//                .body(new Response<List<Department>>(HttpStatus.OK.value(),
//                        "Departments fetched successfully",
//                        departments));


    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getDepartmentById(@PathVariable Long id) {
        logger.debug("Fetching department with ID {}", id);

        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> {
                    return new ResourceNotFoundException("Department not found with id " + id);
                });

        return ResponseEntity.status(HttpStatus.OK)
                .body(department);


//     as return in method  ResponseEntity<Response<Department>>

//        return ResponseEntity.status(HttpStatus.OK).body(
//                new Response<>(HttpStatus.OK.value(),
//                        "Department fetched successfully",
//                        department)
//        );


    }


    @PutMapping("/id")
    public ResponseEntity<?> updateDepartment(
            @PathVariable Long id,
            @RequestBody Department updatedDepartment
    ) {
        logger.trace("Updating department ID {}", id);

        Department department = departmentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Department not found with id " + id));

        department.setDepartmentName(updatedDepartment.getDepartmentName());
        Department saved = departmentRepository.save(department);
        logger.info("Department updated successfully ID {}", id);

        return ResponseEntity.
                status(HttpStatus.OK)
                .body(saved);

// ResponseEntity<Response<Department>>
//        return ResponseEntity.ok(
//                new Response<>(200,
//                        "Department updated successfully",
//                        saved));


    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteDepartment(@PathVariable Long id)
    {
        logger.debug("Fetching department with ID {}", id);

        Department department =
                departmentRepository.findById(id)
                        .orElseThrow(()->
                        {
                            logger.error("Department not found with ID {}", id);
                            return new ResourceNotFoundException("Department not found with ID " + id);
                        });

        departmentRepository.delete(department);

        return ResponseEntity.status(HttpStatus.OK)
                .body(null);

//        ResponseEntity<Response<Void>>
//        return ResponseEntity.ok(
//                new Response<>(200,
//                        "Department deleted successfully",
//                        null))


    }



//    logger.trace("Entering createEmployee method");
//
//logger.debug("Employee payload: {}", employee);
//
//logger.info("Employee created with id {}", savedEmployee.getId());
//
//logger.warn("Department id {} not found", departmentId);
//
//logger.error("Exception occurred", exception);



//    PATCH is used to partially update a resource.
//    Only salary updates.
//    Other fields remain same.
//

//    @PatchMapping("/{id}")
//    public ResponseEntity<Employee> updateEmployeePartially(
//            @PathVariable Long id,
//            @RequestBody Map<String, Object> updates) {
//
//        Employee employee = employeeRepository.findById(id)
//                .orElseThrow(() ->
//                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found"));
//
//        updates.forEach((key, value) -> {
//            switch (key) {
//                case "name":
//                    employee.setName((String) value);
//                    break;
//                case "email":
//                    employee.setEmail((String) value);
//                    break;
//                case "salary":
//                    employee.setSalary(Double.parseDouble(value.toString()));
//                    break;
//            }
//        });
//
//        Employee updated = employeeRepository.save(employee);
//
//        return ResponseEntity.ok(updated);
//    }


}
