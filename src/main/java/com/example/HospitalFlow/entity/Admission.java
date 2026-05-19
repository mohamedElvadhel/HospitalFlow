package com.example.HospitalFlow.entity;

import com.example.HospitalFlow.enums.StatutAdmission;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "admissions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Admission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime dateAdmission;

    private LocalDateTime dateFin;

    @NotBlank(message = "Le motif est obligatoire")
    @Size(max = 255)
    @Column(nullable = false)
    private String motif;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatutAdmission statut;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "service_id", nullable = false)
    private ServiceHospitalier serviceHospitalier;

    @OneToOne(mappedBy = "admission", cascade = CascadeType.ALL, orphanRemoval = true)
    private Triage triage;

    @PrePersist
    void prePersist() {
        if (dateAdmission == null) {
            dateAdmission = LocalDateTime.now();
        }
        if (statut == null) {
            statut = StatutAdmission.EN_ATTENTE;
        }
    }
}