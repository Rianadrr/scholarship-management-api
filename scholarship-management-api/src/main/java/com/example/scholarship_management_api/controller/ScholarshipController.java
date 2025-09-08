package com.example.scholarship_management_api.controller;

import com.example.scholarship_management_api.dto.scholarship.CreateScholarshipRequest;
import com.example.scholarship_management_api.dto.scholarship.UpdateScholarshipRequest;
import com.example.scholarship_management_api.service.ScholarshipService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/scholarships")
public class ScholarshipController {

    private final ScholarshipService scholarshipService;

    public ScholarshipController(ScholarshipService scholarshipService) {
        this.scholarshipService = scholarshipService;
    }

    @PostMapping
    public ResponseEntity<?> createScholarship(@Valid @RequestBody CreateScholarshipRequest request) {
        return scholarshipService.createScholarship(request);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateScholarship(
            @PathVariable Long id,
            @Valid @RequestBody UpdateScholarshipRequest request) {
        return scholarshipService.updateScholarship(id, request);
    }

    @GetMapping
    public ResponseEntity<?> getAllScholarships() {
        return scholarshipService.getAllScholarships();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getScholarshipById(@PathVariable Long id) {
        return scholarshipService.getScholarshipById(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteScholarship(@PathVariable Long id) {
        return scholarshipService.deleteScholarship(id);
    }
}
