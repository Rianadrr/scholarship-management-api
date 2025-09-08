package com.example.scholarship_management_api.dto.applicant;

import lombok.*;
import jakarta.validation.constraints.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateApplicantRequest {

    @Size(min = 3, message = "Name must be at least 3 characters")
    private String name;

    @Email(message = "Email should be valid")
    private String email;

    @DecimalMin(value = "0.0", inclusive = true, message = "GPA must be >= 0.00")
    @DecimalMax(value = "4.0", inclusive = true, message = "GPA must be <= 4.00")
    private Double gpa;
}
