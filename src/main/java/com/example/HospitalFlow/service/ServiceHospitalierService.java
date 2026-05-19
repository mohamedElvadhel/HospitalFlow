package com.example.HospitalFlow.service;

import com.example.HospitalFlow.entity.ServiceHospitalier;
import com.example.HospitalFlow.repository.ServiceHospitalierRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ServiceHospitalierService {

    private final ServiceHospitalierRepository serviceHospitalierRepository;

    @Transactional(readOnly = true)
    public List<ServiceHospitalier> findAll() {
        return serviceHospitalierRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<ServiceHospitalier> findActive() {
        return serviceHospitalierRepository.findByActifTrueOrderByNomAsc();
    }

    @Transactional(readOnly = true)
    public ServiceHospitalier findById(Long id) {
        return serviceHospitalierRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Service introuvable: " + id));
    }

    public ServiceHospitalier save(ServiceHospitalier service) {
        return serviceHospitalierRepository.save(service);
    }

    public void delete(Long id) {
        if (!serviceHospitalierRepository.existsById(id)) {
            throw new EntityNotFoundException("Service introuvable: " + id);
        }
        serviceHospitalierRepository.deleteById(id);
    }
}
