package com.example.HospitalFlow.dto;

import com.example.HospitalFlow.enums.NiveauPriorite;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TriageForm {

    private Long id;

    @NotNull(message = "L'admission est obligatoire")
    private Long admissionId;

    @NotBlank(message = "Les symptômes sont obligatoires")
    @Size(max = 500, message = "Les symptômes ne doivent pas dépasser 500 caractères")
    private String symptomes;

    @DecimalMin(value = "30.0", message = "Température invalide")
    @DecimalMax(value = "45.0", message = "Température invalide")
    private Double temperature;

    @Size(max = 30, message = "La tension ne doit pas dépasser 30 caractères")
    private String tension;

    @NotNull(message = "Le niveau de priorité est obligatoire")
    private NiveauPriorite niveauPriorite;

    @Size(max = 500, message = "Les observations ne doivent pas dépasser 500 caractères")
    private String observations;
}