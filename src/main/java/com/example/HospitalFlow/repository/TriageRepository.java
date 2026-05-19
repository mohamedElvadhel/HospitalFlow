package com.example.HospitalFlow.repository;

import com.example.HospitalFlow.entity.Triage;
import com.example.HospitalFlow.enums.NiveauPriorite;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TriageRepository extends JpaRepository<Triage, Long> {

    Optional<Triage> findByAdmissionId(Long admissionId);

    List<Triage> findByNiveauPriorite(NiveauPriorite niveauPriorite);
}