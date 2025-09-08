package com.example.scholarship_management_api.repository;

import com.example.scholarship_management_api.entity.Applicant;
import com.example.scholarship_management_api.entity.Scholarship;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ApplicantRepo {

    private final Map<Long, Applicant> data = new ConcurrentHashMap<>();
    private final AtomicLong seq = new AtomicLong(0);

    private final ScholarshipRepo scholarshipRepo;

    public ApplicantRepo(ScholarshipRepo scholarshipRepo) {
        this.scholarshipRepo = scholarshipRepo;

        // Ambil data scholarship dari ScholarshipRepo
        Scholarship beasiswa1 = scholarshipRepo.findById(1L).orElse(null);
        Scholarship beasiswa2 = scholarshipRepo.findById(2L).orElse(null);

        // Seed data awal
        save(new Applicant(null, "Rian", "rian@gmail.com", 3.8, beasiswa1));
        save(new Applicant(null, "Steven", "Steven@gmail.com", 3.9, beasiswa2));
    }

    public List<Applicant> findAll() {
        return new ArrayList<>(data.values());
    }

    public Optional<Applicant> findById(Long id) {
        return Optional.ofNullable(data.get(id));
    }

    public Applicant save(Applicant applicant) {
        if (applicant.getId() == null) {
            applicant.setId(seq.incrementAndGet());
        }
        data.put(applicant.getId(), applicant);
        return applicant;
    }

    public void delete(Long id) {
        data.remove(id);
    }

    public boolean exists(Long id) {
        return data.containsKey(id);
    }

    public List<Applicant> findByScholarshipId(Long scholarshipId) {
        List<Applicant> result = new ArrayList<>();
        for (Applicant applicant : data.values()) {
            if (applicant.getScholarship() != null &&
                    applicant.getScholarship().getId().equals(scholarshipId)) {
                result.add(applicant);
            }
        }
        return result;
    }
}
