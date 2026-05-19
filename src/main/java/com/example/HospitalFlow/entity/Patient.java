package com.example.HospitalFlow.entity;

import com.example.HospitalFlow.enums.Sexe;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "patients")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom est obligatoire")
    @Size(max = 60)
    @Column(nullable = false, length = 60)
    private String nom;

    @NotBlank(message = "Le prénom est obligatoire")
    @Size(max = 60)
    @Column(nullable = false, length = 60)
    private String prenom;

    @Size(max = 30)
    @Column(length = 30)
    private String telephone;

    @Past(message = "La date de naissance doit être dans le passé")
    private LocalDate dateNaissance;

    @NotNull(message = "Le sexe est obligatoire")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private Sexe sexe;

    @Size(max = 150)
    @Column(length = 150)
    private String adresse;

    @OneToMany(mappedBy = "patient")
    @Builder.Default
    private List<Admission> admissions = new ArrayList<>();

    public String getNomComplet() {
        return (prenom == null ? "" : prenom) + " " + (nom == null ? "" : nom);
    }
}
