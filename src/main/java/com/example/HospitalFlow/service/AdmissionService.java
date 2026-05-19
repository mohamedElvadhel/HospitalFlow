package com.example.HospitalFlow.service;

import com.example.HospitalFlow.entity.Admission;
import com.example.HospitalFlow.entity.Patient;
import com.example.HospitalFlow.entity.ServiceHospitalier;
import com.example.HospitalFlow.enums.StatutAdmission;
import com.example.HospitalFlow.repository.AdmissionRepository;
import com.example.HospitalFlow.repository.PatientRepository;
import com.example.HospitalFlow.repository.ServiceHospitalierRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AdmissionService {

    private final AdmissionRepository admissionRepository;
    private final PatientRepository patientRepository;
    private final ServiceHospitalierRepository serviceHospitalierRepository;

    @Transactional(readOnly = true)
    public Page<Admission> findAll(Pageable pageable) {
        return admissionRepository.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public Page<Admission> search(String keyword, StatutAdmission statut, Long serviceId, Pageable pageable) {
        return admissionRepository.search(keyword, statut, serviceId, pageable);
    }

    @Transactional(readOnly = true)
    public Admission findById(Long id) {
        return admissionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Admission introuvable: " + id));
    }

    public Admission create(Long patientId, Long serviceId, String motif) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new EntityNotFoundException("Patient introuvable: " + patientId));

        ServiceHospitalier service = serviceHospitalierRepository.findById(serviceId)
                .orElseThrow(() -> new EntityNotFoundException("Service introuvable: " + serviceId));

        Admission admission = Admission.builder()
                .patient(patient)
                .serviceHospitalier(service)
                .motif(motif)
                .statut(StatutAdmission.EN_ATTENTE)
                .dateAdmission(LocalDateTime.now())
                .build();

        return admissionRepository.save(admission);
    }

    public Admission updateStatut(Long admissionId, StatutAdmission statut) {
        Admission admission = findById(admissionId);
        admission.setStatut(statut);

        if (statut == StatutAdmission.TERMINEE || statut == StatutAdmission.ANNULEE) {
            admission.setDateFin(LocalDateTime.now());
        }

        return admissionRepository.save(admission);
    }

    @Transactional(readOnly = true)
    public List<Admission> findQueue() {
        return admissionRepository.findQueueByStatut(StatutAdmission.EN_ATTENTE);
    }

    public void delete(Long id) {
        if (!admissionRepository.existsById(id)) {
            throw new EntityNotFoundException("Admission introuvable: " + id);
        }
        admissionRepository.deleteById(id);
    }
}
