package com.example.scholarship_management_api.dto.scholarship;

import lombok.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateScholarshipRequest {

    @NotBlank(message = "Name is mandatory")
    @Size(min = 3, message = "Name must be at least 3 characters")
    private String name;

    private String description;

    @NotNull(message = "Open date is mandatory")
    private LocalDate openDate;

    @NotNull(message = "Close date is mandatory")
    private LocalDate closeDate;

    @NotNull(message = "Quota is mandatory")
    @Min(value = 1, message = "Quota must be at least 1")
    private Integer quota;
}
