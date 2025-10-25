package com.learning.SpringBootWebTutorial.SpringBootWebTutorial.service.impl;

import com.learning.SpringBootWebTutorial.SpringBootWebTutorial.dto.EmployeeDTO;
import com.learning.SpringBootWebTutorial.SpringBootWebTutorial.entity.EmployeeEntity;
import com.learning.SpringBootWebTutorial.SpringBootWebTutorial.repository.EmployeeRepository;
import com.learning.SpringBootWebTutorial.SpringBootWebTutorial.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.util.ReflectionUtils;
import org.springframework.stereotype.Service;

import java.lang.reflect.Field;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final ModelMapper modelMapper;

    @Override
    public EmployeeDTO addEmployee(EmployeeDTO inputEmployee) {
        EmployeeEntity toSaveEmployee = modelMapper.map(inputEmployee, EmployeeEntity.class);
        EmployeeEntity newEmployee = employeeRepository.save(toSaveEmployee);
        return modelMapper.map(newEmployee, EmployeeDTO.class);
    }

    @Override
    public List<EmployeeDTO> getEmployees() {
        return employeeRepository.findAll().stream()
                .map(employee -> modelMapper.map(employee, EmployeeDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public Optional<EmployeeDTO> getEmployeeById(Long id) {
        Optional<EmployeeEntity> employee = employeeRepository.findById(id);
        return employee.map(employee1 -> modelMapper.map(employee1, EmployeeDTO.class));
    }

     @Override
    public EmployeeDTO updateEmployeeById(Long id, EmployeeDTO inputEmployee) {
        boolean ifExists = employeeRepository.existsById(id);
        if (!ifExists) return null;
        EmployeeEntity toUpdateEmployee = modelMapper.map(inputEmployee, EmployeeEntity.class);
        toUpdateEmployee.setId(id);
        EmployeeEntity savedEmployee = employeeRepository.save(toUpdateEmployee);
        return modelMapper.map(savedEmployee, EmployeeDTO.class);
    }

    @Override
    public EmployeeDTO updatePartialEmployee(Long id, Map<String, Object> inputEmployee) {
        boolean ifExists = employeeRepository.existsById(id);
        if (!ifExists) return null;
        EmployeeEntity employee = employeeRepository.findById(id).orElseThrow();
        inputEmployee.forEach((fieldName, value) -> {
            Field fieldToBeUpdated = ReflectionUtils.getRequiredField(EmployeeEntity.class, fieldName);
            fieldToBeUpdated.setAccessible(true);

            Class<?> fieldType = fieldToBeUpdated.getType();
            // ✅ Handle String
            if (fieldType.equals(String.class)) {
                ReflectionUtils.setField(fieldToBeUpdated, employee, String.valueOf(value));
            } // ✅ Handle Integer
            else if (fieldType.equals(Integer.class)) {
                ReflectionUtils.setField(fieldToBeUpdated, employee, Integer.valueOf(value.toString()));
            }  // ✅ Handle Long
            else if (fieldType.equals(Long.class)) {
                ReflectionUtils.setField(fieldToBeUpdated, employee, Long.valueOf(value.toString()));
            }
            // ✅ Handle Double
            else if (fieldType.equals(Double.class)) {
                ReflectionUtils.setField(fieldToBeUpdated, employee, Double.valueOf(value.toString()));
            }
            // ✅ Handle Boolean
            else if (fieldType.equals(Boolean.class)) {
                ReflectionUtils.setField(fieldToBeUpdated, employee, Boolean.valueOf(value.toString()));
            }
            // ✅ Handle LocalDate (expects yyyy-MM-dd)
            else if (fieldType.equals(LocalDate.class)) {
                if (value != null) {
                    LocalDate dateValue = LocalDate.parse(value.toString());
                    ReflectionUtils.setField(fieldToBeUpdated, employee, dateValue);
                }
            }
            // ✅ Fallback for unknown types
            else {
                ReflectionUtils.setField(fieldToBeUpdated, employee, value);
            }
        });
        return modelMapper.map(employeeRepository.save(employee), EmployeeDTO.class);
    }

    @Override
    public boolean deleteEmployee(Long id) {
        boolean ifExists = employeeRepository.existsById(id);
        if (!ifExists) return false;
        employeeRepository.deleteById(id);
        return true;
    }
}
