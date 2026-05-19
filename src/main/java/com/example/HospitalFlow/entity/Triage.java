package com.example.HospitalFlow.entity;

import com.example.HospitalFlow.enums.NiveauPriorite;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Table(name = "triages")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Triage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Les symptômes sont obligatoires")
    @Size(max = 500)
    @Column(nullable = false, length = 500)
    private String symptomes;

    @DecimalMin(value = "30.0", message = "Température invalide")
    @DecimalMax(value = "45.0", message = "Température invalide")
    private Double temperature;

    @Size(max = 30)
    @Column(length = 30)
    private String tension;

    @NotNull(message = "Le niveau de priorité est obligatoire")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private NiveauPriorite niveauPriorite;

    @Column(nullable = false)
    private Integer ordrePriorite;

    @Size(max = 500)
    @Column(length = 500)
    private String observations;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "admission_id", nullable = false, unique = true)
    private Admission admission;

    @PrePersist
    @PreUpdate
    void syncOrdrePriorite() {
        if (niveauPriorite != null) {
            ordrePriorite = niveauPriorite.getOrdre();
        }
    }
}