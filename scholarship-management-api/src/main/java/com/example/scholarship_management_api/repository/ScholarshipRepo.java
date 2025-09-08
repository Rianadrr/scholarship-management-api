package com.example.scholarship_management_api.repository;

import com.example.scholarship_management_api.entity.Scholarship;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ScholarshipRepo {

    private final Map<Long, Scholarship> data = new ConcurrentHashMap<>();
    private final AtomicLong seq = new AtomicLong(0);

    public ScholarshipRepo() {
        save(new Scholarship(null, "Beasiswa Prestasi",
                "Beasiswa untuk mahasiswa berprestasi",
                LocalDate.of(2025, 1, 1),
                LocalDate.of(2025, 3, 31),
                50));

        save(new Scholarship(null, "Beasiswa Riset",
                "Beasiswa khusus untuk penelitian",
                LocalDate.of(2025, 2, 1),
                LocalDate.of(2025, 4, 30),
                30));
    }

    public List<Scholarship> findAll() {
        return new ArrayList<>(data.values());
    }

    public Optional<Scholarship> findById(Long id) {
        return Optional.ofNullable(data.get(id));
    }

    public Scholarship save(Scholarship scholarship) {
        if (scholarship.getId() == null) {
            scholarship.setId(seq.incrementAndGet());
        }
        data.put(scholarship.getId(), scholarship);
        return scholarship;
    }

    public void delete(Long id) {
        data.remove(id);
    }

    public boolean exists(Long id) {
        return data.containsKey(id);
    }
}
