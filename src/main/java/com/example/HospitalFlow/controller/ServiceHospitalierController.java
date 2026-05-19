package com.example.HospitalFlow.controller;

import com.example.HospitalFlow.entity.ServiceHospitalier;
import com.example.HospitalFlow.service.ServiceHospitalierService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/services")
@RequiredArgsConstructor
public class ServiceHospitalierController {

    private final ServiceHospitalierService serviceHospitalierService;

    @GetMapping
    public String listServices(Model model) {

        model.addAttribute(
                "services",
                serviceHospitalierService.findAll()
        );

        return "services/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {

        model.addAttribute(
                "serviceHospitalier",
                new ServiceHospitalier()
        );

        return "services/form";
    }

    @PostMapping("/save")
    public String saveService(
            @Valid @ModelAttribute("serviceHospitalier")
            ServiceHospitalier serviceHospitalier,
            BindingResult result
    ) {

        if (result.hasErrors()) {
            return "services/form";
        }

        serviceHospitalierService.save(serviceHospitalier);

        return "redirect:/services";
    }

    @GetMapping("/{id}/edit")
    public String editService(
            @PathVariable Long id,
            Model model
    ) {

        model.addAttribute(
                "serviceHospitalier",
                serviceHospitalierService.findById(id)
        );

        return "services/form";
    }

    @GetMapping("/{id}/delete")
    public String deleteService(@PathVariable Long id) {

        serviceHospitalierService.delete(id);

        return "redirect:/services";
    }
}