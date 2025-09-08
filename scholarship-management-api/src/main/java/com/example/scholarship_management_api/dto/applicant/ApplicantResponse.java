package com.example.scholarship_management_api.dto.applicant;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplicantResponse {

    private Long id;
    private String name;
    private String email;
    private Double gpa;
    private String scholarshipName;
}
