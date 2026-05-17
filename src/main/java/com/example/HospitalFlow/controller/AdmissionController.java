package com.example.HospitalFlow.controller;

import com.example.HospitalFlow.enums.StatutAdmission;
import com.example.HospitalFlow.service.AdmissionService;
import com.example.HospitalFlow.service.PatientService;
import com.example.HospitalFlow.service.ServiceHospitalierService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admissions")
@RequiredArgsConstructor
public class AdmissionController {

    private final AdmissionService admissionService;
    private final PatientService patientService;
    private final ServiceHospitalierService serviceHospitalierService;

    @GetMapping
    public String listAdmissions(
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(required = false) StatutAdmission statut,
            @RequestParam(required = false) Long serviceId,
            @RequestParam(defaultValue = "0") int page,
            Model model
    ) {

        var admissions = admissionService.search(
                keyword,
                statut,
                serviceId,
                PageRequest.of(page, 5)
        );

        model.addAttribute("admissions", admissions);
        model.addAttribute("services", serviceHospitalierService.findActive());

        model.addAttribute("keyword", keyword);
        model.addAttribute("statut", statut);
        model.addAttribute("serviceId", serviceId);

        return "admissions/list";
    }

    @GetMapping("/new")
    public String admissionForm(Model model) {

        model.addAttribute("patients",
                patientService.findAll(PageRequest.of(0, 100)).getContent());

        model.addAttribute("services",
                serviceHospitalierService.findActive());

        return "admissions/form";
    }

    @PostMapping("/save")
    public String saveAdmission(
            @RequestParam Long patientId,
            @RequestParam Long serviceId,
            @RequestParam String motif
    ) {

        admissionService.create(patientId, serviceId, motif);

        return "redirect:/admissions";
    }

    @GetMapping("/{id}/delete")
    public String deleteAdmission(@PathVariable Long id) {

        admissionService.delete(id);

        return "redirect:/admissions";
    }

    @GetMapping("/{id}/start")
    public String startAdmission(@PathVariable Long id) {

        admissionService.updateStatut(id, StatutAdmission.EN_COURS);

        return "redirect:/queue";
    }

    @GetMapping("/{id}/finish")
    public String finishAdmission(@PathVariable Long id) {

        admissionService.updateStatut(id, StatutAdmission.TERMINEE);

        return "redirect:/queue";
    }
}
