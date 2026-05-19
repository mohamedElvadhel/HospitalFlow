package com.example.HospitalFlow.service;

import com.example.HospitalFlow.enums.StatutAdmission;
import com.example.HospitalFlow.repository.AdmissionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DashboardService {

    private final AdmissionRepository admissionRepository;

    public Map<String, Long> getStats() {
        LocalDate today = LocalDate.now();
        LocalDateTime start = today.atStartOfDay();
        LocalDateTime end = today.atTime(LocalTime.MAX);

        return Map.of(
                "admissionsToday", admissionRepository.countByDateAdmissionBetween(start, end),
                "enAttente", admissionRepository.countByStatut(StatutAdmission.EN_ATTENTE),
                "enCours", admissionRepository.countByStatut(StatutAdmission.EN_COURS),
                "terminees", admissionRepository.countByStatut(StatutAdmission.TERMINEE)
        );
    }
}