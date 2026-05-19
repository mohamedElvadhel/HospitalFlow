package com.example.HospitalFlow.repository;

import com.example.HospitalFlow.entity.Admission;
import com.example.HospitalFlow.enums.StatutAdmission;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface AdmissionRepository extends JpaRepository<Admission, Long> {

    @Query("""
            select a from Admission a
            join a.patient p
            join a.serviceHospitalier s
            left join a.triage t
            where (:keyword is null or :keyword = ''
                   or lower(p.nom) like lower(concat('%', :keyword, '%'))
                   or lower(p.prenom) like lower(concat('%', :keyword, '%'))
                   or lower(a.motif) like lower(concat('%', :keyword, '%')))
              and (:statut is null or a.statut = :statut)
              and (:serviceId is null or s.id = :serviceId)
            """)
    Page<Admission> search(
            @Param("keyword") String keyword,
            @Param("statut") StatutAdmission statut,
            @Param("serviceId") Long serviceId,
            Pageable pageable
    );

    @Query("""
            select a from Admission a
            join fetch a.patient
            join fetch a.serviceHospitalier
            join fetch a.triage t
            where a.statut = :statut
            order by t.ordrePriorite asc, a.dateAdmission asc
            """)
    List<Admission> findQueueByStatut(@Param("statut") StatutAdmission statut);

    long countByStatut(StatutAdmission statut);

    long countByDateAdmissionBetween(LocalDateTime start, LocalDateTime end);
}
