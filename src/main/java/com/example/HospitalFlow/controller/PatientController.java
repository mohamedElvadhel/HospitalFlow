package com.example.HospitalFlow.controller;

import com.example.HospitalFlow.entity.Patient;
import com.example.HospitalFlow.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    @GetMapping
    public String listPatients(
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "0") int page,
            Model model
    ) {

        var patients = patientService.search(
                keyword,
                PageRequest.of(page, 5)
        );

        model.addAttribute("patients", patients);
        model.addAttribute("keyword", keyword);

        return "patients/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {

        model.addAttribute("patient", new Patient());

        return "patients/form";
    }

    @PostMapping("/save")
    public String savePatient(
            @Valid @ModelAttribute("patient") Patient patient,
            BindingResult result
    ) {

        if (result.hasErrors()) {
            return "patients/form";
        }

        patientService.save(patient);

        return "redirect:/patients";
    }

    @GetMapping("/{id}/edit")
    public String editPatient(
            @PathVariable Long id,
            Model model
    ) {

        model.addAttribute("patient", patientService.findById(id));

        return "patients/form";
    }

    @GetMapping("/{id}/delete")
    public String deletePatient(@PathVariable Long id) {

        patientService.delete(id);

        return "redirect:/patients";
    }

    @GetMapping("/{id}")
    public String patientDetails(
            @PathVariable Long id,
            Model model
    ) {

        model.addAttribute(
                "patient",
                patientService.findById(id)
        );

        return "patients/details";
    }
}