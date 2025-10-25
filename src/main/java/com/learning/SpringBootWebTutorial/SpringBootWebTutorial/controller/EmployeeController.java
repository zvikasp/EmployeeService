package com.learning.SpringBootWebTutorial.SpringBootWebTutorial.controller;

import com.learning.SpringBootWebTutorial.SpringBootWebTutorial.dto.EmployeeDTO;
import com.learning.SpringBootWebTutorial.SpringBootWebTutorial.service.EmployeeService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    private static final Logger logger = LoggerFactory.getLogger(EmployeeController.class);

    @PostMapping
    public ResponseEntity<EmployeeDTO> addEmployee(@RequestBody @Valid EmployeeDTO inputEmployee) {
        logger.info("Inside createNewEmployee {}", inputEmployee);
        EmployeeDTO employeeDTO = employeeService.addEmployee(inputEmployee);
        return new ResponseEntity<>(employeeDTO,HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<EmployeeDTO>> getEmployees() {
        logger.info("Inside getEmployees");
        return ResponseEntity.ok(employeeService.getEmployees());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable Long id) {
        logger.info("Inside getEmployeeById {}", id);
//        Optional<EmployeeDTO> employeeDTO = employeeService.getEmployeeById(id);
//        return employeeDTO
//                .map(employeeDTO1 -> ResponseEntity.ok(employeeDTO1))
//                .orElse(ResponseEntity.notFound().build());

        return employeeService.getEmployeeById(id)
                .map(ResponseEntity::ok)
                .orElseGet(()->ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeDTO> updateEmployeeById(@PathVariable Long id, @RequestBody EmployeeDTO inputEmployee) {
        logger.info("Inside updateEmployeeById {}, {}", id, inputEmployee);
        EmployeeDTO employeeDTO = employeeService.updateEmployeeById(id, inputEmployee);
        if (null == employeeDTO)
            return ResponseEntity.notFound().build();
        return new ResponseEntity<>(employeeDTO, HttpStatus.ACCEPTED);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<EmployeeDTO> updatePartialEmployee(@PathVariable Long id, @RequestBody Map<String, Object> inputEmployee) {
        logger.info("Inside updatePartialEmployee {}, {}", id, inputEmployee);
        EmployeeDTO employeeDTO = employeeService.updatePartialEmployee(id, inputEmployee);
        if (null == employeeDTO)
            return ResponseEntity.notFound().build();
        return new ResponseEntity<>(employeeDTO, HttpStatus.ACCEPTED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteEmployee(@PathVariable Long id) {
        logger.info("Deleting employee ID: {}", id);
        boolean gotDeleted = employeeService.deleteEmployee(id);
        if (gotDeleted) return ResponseEntity.ok(true);
        return ResponseEntity.notFound().build();
    }
}
