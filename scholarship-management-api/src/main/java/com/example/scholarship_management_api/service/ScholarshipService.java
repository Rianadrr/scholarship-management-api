package com.example.scholarship_management_api.service;

import com.example.scholarship_management_api.dto.scholarship.CreateScholarshipRequest;
import com.example.scholarship_management_api.dto.scholarship.UpdateScholarshipRequest;
import com.example.scholarship_management_api.dto.scholarship.ScholarshipResponse;
import com.example.scholarship_management_api.entity.Scholarship;
import com.example.scholarship_management_api.repository.ScholarshipRepo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ScholarshipService {

    private final ScholarshipRepo scholarshipRepo;

    public ScholarshipService(ScholarshipRepo scholarshipRepo) {
        this.scholarshipRepo = scholarshipRepo;
    }

    // Tambah beasiswa baru
    public ResponseEntity<?> createScholarship(CreateScholarshipRequest request) {
        // Validasi tanggal
        if (request.getOpenDate().isAfter(request.getCloseDate())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Open date must be before close date");
        }

        Scholarship scholarship = Scholarship.builder()
                .name(request.getName())
                .description(request.getDescription())
                .openDate(request.getOpenDate())
                .closeDate(request.getCloseDate())
                .quota(request.getQuota())
                .build();

        Scholarship saved = scholarshipRepo.save(scholarship);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapToResponse(saved));
    }

    // Update data beasiswa
    public ResponseEntity<?> updateScholarship(Long id, UpdateScholarshipRequest request) {
        Optional<Scholarship> optional = scholarshipRepo.findById(id);
        if (optional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Scholarship not found");
        }

        Scholarship existing = optional.get();

        if (request.getName() != null) existing.setName(request.getName());
        if (request.getDescription() != null) existing.setDescription(request.getDescription());
        if (request.getOpenDate() != null) existing.setOpenDate(request.getOpenDate());
        if (request.getCloseDate() != null) existing.setCloseDate(request.getCloseDate());
        if (request.getQuota() != null) existing.setQuota(request.getQuota());

        if (existing.getOpenDate().isAfter(existing.getCloseDate())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Open date must be before close date");
        }

        Scholarship updated = scholarshipRepo.save(existing);
        return ResponseEntity.ok(mapToResponse(updated));
    }


    // Ambil semua beasiswa
    public ResponseEntity<List<ScholarshipResponse>> getAllScholarships() {
        List<ScholarshipResponse> list = scholarshipRepo.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    public ResponseEntity<?> getScholarshipById(Long id) {
        Optional<Scholarship> optional = scholarshipRepo.findById(id);
        if (optional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Scholarship not found");
        }
        Scholarship scholarship = optional.get();
        return ResponseEntity.ok(mapToResponse(scholarship));
    }


    // Hapus beasiswa
    public ResponseEntity<?> deleteScholarship(Long id) {
        if (!scholarshipRepo.exists(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Scholarship not found");
        }
        scholarshipRepo.delete(id);
        return ResponseEntity.ok("Scholarship deleted successfully");
    }

    // Konversi entity ke DTO
    private ScholarshipResponse mapToResponse(Scholarship scholarship) {
        return ScholarshipResponse.builder()
                .id(scholarship.getId())
                .name(scholarship.getName())
                .description(scholarship.getDescription())
                .openDate(scholarship.getOpenDate())
                .closeDate(scholarship.getCloseDate())
                .quota(scholarship.getQuota())
                .build();
    }
}
