package com.example.HospitalFlow.enums;
import lombok.Getter;

@Getter
public enum NiveauPriorite {
    CRITIQUE(1),
    URGENT(2),
    STANDARD(3);

    private final int ordre;

    NiveauPriorite(int ordre) {
        this.ordre = ordre;
    }
}
