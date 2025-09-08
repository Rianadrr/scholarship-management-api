package com.example.scholarship_management_api.service;

import com.example.scholarship_management_api.dto.applicant.CreateApplicantRequest;
import com.example.scholarship_management_api.dto.applicant.UpdateApplicantRequest;
import com.example.scholarship_management_api.dto.applicant.ApplicantResponse;
import com.example.scholarship_management_api.entity.Applicant;
import com.example.scholarship_management_api.entity.Scholarship;
import com.example.scholarship_management_api.repository.ApplicantRepo;
import com.example.scholarship_management_api.repository.ScholarshipRepo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ApplicantService {

    private final ApplicantRepo applicantRepo;
    private final ScholarshipRepo scholarshipRepo;

    public ApplicantService(ApplicantRepo applicantRepo, ScholarshipRepo scholarshipRepo) {
        this.applicantRepo = applicantRepo;
        this.scholarshipRepo = scholarshipRepo;
    }

    // Daftar beasiswa baru
    public ResponseEntity<?> createApplicant(CreateApplicantRequest request) {
        // Cek scholarship ada
        Scholarship scholarship = scholarshipRepo.findById(request.getScholarshipId()).orElse(null);
        if (scholarship == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Scholarship not found");
        }

        long currentCount = applicantRepo.findByScholarshipId(scholarship.getId()).size();
        if (currentCount >= scholarship.getQuota()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Scholarship quota is full");
        }

        LocalDate today = LocalDate.now();
        if (today.isBefore(scholarship.getOpenDate()) || today.isAfter(scholarship.getCloseDate())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Scholarship registration is closed");
        }

        Applicant applicant = Applicant.builder()
                .name(request.getName())
                .email(request.getEmail())
                .gpa(request.getGpa())
                .scholarship(scholarship)
                .build();

        Applicant saved = applicantRepo.save(applicant);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(mapToResponse(saved));
    }

    // Update Applicant
    public ResponseEntity<?> updateApplicant(Long id, UpdateApplicantRequest request) {
        Optional<Applicant> optional = applicantRepo.findById(id);
        if (optional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Applicant not found");
        }

        Applicant existing = optional.get();

        if (request.getName() != null) existing.setName(request.getName());
        if (request.getEmail() != null) existing.setEmail(request.getEmail());
        if (request.getGpa() != null) existing.setGpa(request.getGpa());

        Applicant updated = applicantRepo.save(existing);

        return ResponseEntity.ok(mapToResponse(updated));
    }


    // Ambil semua pendaftar
    public ResponseEntity<List<ApplicantResponse>> getAllApplicants() {
        List<ApplicantResponse> list = applicantRepo.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    public ResponseEntity<?> getApplicantById(Long id) {
        Optional<Applicant> optional = applicantRepo.findById(id);
        if (optional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Applicant not found");
        }

        Applicant applicant = optional.get();
        return ResponseEntity.ok(mapToResponse(applicant));
    }

    // Hapus pendaftar
    public ResponseEntity<?> deleteApplicant(Long id) {
        if (!applicantRepo.exists(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Applicant not found");
        }
        applicantRepo.delete(id);
        return ResponseEntity.ok("Applicant deleted successfully");
    }

    // Ambil semua pendaftar berdasarkan beasiswa
    public ResponseEntity<List<ApplicantResponse>> getApplicantsByScholarshipId(Long scholarshipId) {
        List<ApplicantResponse> list = applicantRepo.findByScholarshipId(scholarshipId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    // Konversi entity ke DTO
    private ApplicantResponse mapToResponse(Applicant applicant) {
        return ApplicantResponse.builder()
                .id(applicant.getId())
                .name(applicant.getName())
                .email(applicant.getEmail())
                .gpa(applicant.getGpa())
                .scholarshipName(applicant.getScholarship() != null ? applicant.getScholarship().getName() : null)
                .build();
    }
}
