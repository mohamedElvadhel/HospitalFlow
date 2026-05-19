package com.example.HospitalFlow.repository;

import com.example.HospitalFlow.entity.ServiceHospitalier;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ServiceHospitalierRepository extends JpaRepository<ServiceHospitalier, Long> {

    Optional<ServiceHospitalier> findByNom(String nom);

    boolean existsByNom(String nom);

    List<ServiceHospitalier> findByActifTrueOrderByNomAsc();
}