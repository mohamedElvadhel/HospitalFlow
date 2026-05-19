package com.example.HospitalFlow.dto;

import com.example.HospitalFlow.enums.StatutAdmission;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AdmissionForm {

    private Long id;

    @NotNull(message = "Le patient est obligatoire")
    private Long patientId;

    @NotNull(message = "Le service hospitalier est obligatoire")
    private Long serviceId;

    @NotBlank(message = "Le motif est obligatoire")
    @Size(max = 255, message = "Le motif ne doit pas dépasser 255 caractères")
    private String motif;

    private StatutAdmission statut;
}