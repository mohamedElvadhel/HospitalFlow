package com.example.HospitalFlow.service;

import com.example.HospitalFlow.entity.Admission;
import com.example.HospitalFlow.entity.Triage;
import com.example.HospitalFlow.enums.StatutAdmission;
import com.example.HospitalFlow.repository.AdmissionRepository;
import com.example.HospitalFlow.repository.TriageRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class TriageService {

    private final TriageRepository triageRepository;
    private final AdmissionRepository admissionRepository;

    @Transactional(readOnly = true)
    public Triage findByAdmissionId(Long admissionId) {
        return triageRepository.findByAdmissionId(admissionId)
                .orElseThrow(() -> new EntityNotFoundException("Triage introuvable pour admission: " + admissionId));
    }

    public Triage saveForAdmission(Long admissionId, Triage triageInput) {
        Admission admission = admissionRepository.findById(admissionId)
                .orElseThrow(() -> new EntityNotFoundException("Admission introuvable: " + admissionId));

        Triage triage = triageRepository.findByAdmissionId(admissionId).orElseGet(Triage::new);

        triage.setAdmission(admission);
        triage.setSymptomes(triageInput.getSymptomes());
        triage.setTemperature(triageInput.getTemperature());
        triage.setTension(triageInput.getTension());
        triage.setNiveauPriorite(triageInput.getNiveauPriorite());
        triage.setObservations(triageInput.getObservations());

        admission.setTriage(triage);
        admission.setStatut(StatutAdmission.EN_ATTENTE);

        return triageRepository.save(triage);
    }

    public void delete(Long id) {
        if (!triageRepository.existsById(id)) {
            throw new EntityNotFoundException("Triage introuvable: " + id);
        }
        triageRepository.deleteById(id);
    }
}