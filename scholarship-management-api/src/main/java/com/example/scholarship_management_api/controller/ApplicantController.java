package com.example.scholarship_management_api.controller;

import com.example.scholarship_management_api.dto.applicant.CreateApplicantRequest;
import com.example.scholarship_management_api.dto.applicant.UpdateApplicantRequest;
import com.example.scholarship_management_api.service.ApplicantService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/applicants")
public class ApplicantController {

    private final ApplicantService applicantService;

    public ApplicantController(ApplicantService applicantService) {
        this.applicantService = applicantService;
    }

    @PostMapping
    public ResponseEntity<?> createApplicant(@Valid @RequestBody CreateApplicantRequest request) {
        return applicantService.createApplicant(request);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateApplicant(
            @PathVariable Long id,
            @Valid @RequestBody UpdateApplicantRequest request) {
        return applicantService.updateApplicant(id, request);
    }

    @GetMapping
    public ResponseEntity<?> getAllApplicants() {
        return applicantService.getAllApplicants();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getApplicantById(@PathVariable Long id) {
        return applicantService.getApplicantById(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteApplicant(@PathVariable Long id) {
        return applicantService.deleteApplicant(id);
    }

    @GetMapping("/scholarship/{scholarshipId}")
    public ResponseEntity<?> getApplicantsByScholarshipId(@PathVariable Long scholarshipId) {
        return applicantService.getApplicantsByScholarshipId(scholarshipId);
    }
}
