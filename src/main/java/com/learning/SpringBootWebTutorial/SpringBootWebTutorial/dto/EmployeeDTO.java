package com.learning.SpringBootWebTutorial.SpringBootWebTutorial.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDTO {

    private Long id;

    @NotBlank(message = "Name is mandatory")
    @Size(min = 3, max = 20, message = "Employee name length should be in the range: [3, 20]")
    private String name;

    @Email(message = "Email should be a valid email")
    @NotBlank(message = "Email is mandatory")
    private String email;

    @NotNull(message = "Age is mandatory")
    @Min(value = 18, message = "Age cannot be less than 18")
    @Max(value = 58, message = "Age cannot be more than 58")
    private Integer age;

    @NotBlank(message = "Role is mandatory")
    @Pattern(regexp = "^(ADMIN|USER)$", message = "Role of Employee can be either ADMIN or USER")
    private String role; // ADMIN, USER

    @NotNull(message = "Salary is mandatory")
    @Positive(message = "Salary of Employee should be positive")
    @Digits(integer = 6, fraction = 2, message="The salary should be in the form XXXXXX.YY")
    @DecimalMin(value = "1000.00")
    @DecimalMax(value = "100000.99")
    private Double salary;

    @NotNull(message = "DateOfJoining should not be null")
    @PastOrPresent(message = "DateOfJoining field in Employee cannot be future date")
    private LocalDate dateOfJoining;

    @NotNull(message = "Employee [Active] status should not be null")
    @AssertTrue(message = "Employee should be active")
    private Boolean isActive;
}
