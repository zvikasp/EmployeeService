package com.learning.SpringBootWebTutorial.SpringBootWebTutorial.service;

import com.learning.SpringBootWebTutorial.SpringBootWebTutorial.dto.EmployeeDTO;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface EmployeeService {
    EmployeeDTO addEmployee(EmployeeDTO employeeDTO);

    List<EmployeeDTO> getEmployees();

    Optional<EmployeeDTO> getEmployeeById(Long id);

    EmployeeDTO updateEmployeeById(Long id, EmployeeDTO inputEmployee);

    EmployeeDTO updatePartialEmployee(Long id, Map<String, Object> inputEmployee);

    boolean deleteEmployee(Long id);

}
