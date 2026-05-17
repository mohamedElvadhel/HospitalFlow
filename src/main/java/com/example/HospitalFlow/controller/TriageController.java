package com.example.HospitalFlow.controller;

import com.example.HospitalFlow.entity.Triage;
import com.example.HospitalFlow.service.AdmissionService;
import com.example.HospitalFlow.service.TriageService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/triages")
@RequiredArgsConstructor
public class TriageController {

    private final TriageService triageService;
    private final AdmissionService admissionService;

    @GetMapping("/new/{admissionId}")
    public String triageForm(
            @PathVariable Long admissionId,
            Model model
    ) {

        model.addAttribute("triage", new Triage());

        model.addAttribute(
                "admission",
                admissionService.findById(admissionId)
        );

        return "triages/form";
    }

    @PostMapping("/save/{admissionId}")
    public String saveTriage(
            @PathVariable Long admissionId,
            @Valid @ModelAttribute("triage") Triage triage,
            BindingResult result,
            Model model
    ) {

        if (result.hasErrors()) {

            model.addAttribute(
                    "admission",
                    admissionService.findById(admissionId)
            );

            return "triages/form";
        }

        triageService.saveForAdmission(admissionId, triage);

        return "redirect:/queue";
    }
}