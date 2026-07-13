package edu.project.StudentManagment.DTO.Student;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UpdateStudentRequestDto {


    @NotBlank(message = "First name is required")
    @Size(min = 2, max = 100, message = "First name must be between 2 and 100 characters")
    private String firstName;


    @NotBlank(message = "Last name is required")
    @Size(min = 2, max = 100, message = "Last name must be between 2 and 100 characters")
    private String lastName;


    @NotBlank(message = "Gender is required")
    @Pattern(regexp = "Male|Female", message = "Gender must be Male or Female")
    private String gender;


    @NotNull(message = "Age is required")
    @Min(value = 10, message = "Age must be at least 10")
    @Max(value = 100, message = "Age must not exceed 100")
    private Integer age;


    @NotBlank(message = "Address is required")
    @Size(max = 250, message = "Address must not exceed 250 characters")
    private String address;


    @NotBlank(message = "Phone is required")
    @Size(min = 9, max = 11, message = "Phone must be between 9 and 11 digits")
    @Pattern(regexp = "\\d+", message = "Phone must contain only numbers")
    private String phone;


    @NotBlank(message = "Parent phone is required")
    @Size(min = 9, max = 11, message = "Parent phone must be between 9 and 11 digits")
    @Pattern(regexp = "\\d+", message = "Parent phone must contain only numbers")
    private String parentPhone;


    @NotNull(message = "Department is required")
    private Integer departmentId;
}