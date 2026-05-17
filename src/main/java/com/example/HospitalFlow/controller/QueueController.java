package com.example.HospitalFlow.controller;

import com.example.HospitalFlow.service.AdmissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class QueueController {

    private final AdmissionService admissionService;

    @GetMapping("/queue")
    public String queue(Model model) {

        model.addAttribute(
                "queue",
                admissionService.findQueue()
        );

        return "queue/index";
    }
}