package com.example.HospitalFlow.controller;

import com.example.HospitalFlow.entity.AppUser;
import com.example.HospitalFlow.entity.Role;
import com.example.HospitalFlow.repository.AppUserRepository;
import com.example.HospitalFlow.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.Set;

@Controller
@RequiredArgsConstructor
@RequestMapping("/register")
public class RegisterController {

    private final AppUserRepository appUserRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @GetMapping
    public String registerForm(Model model) {

        model.addAttribute("user", new AppUser());

        return "auth/register";
    }

    @PostMapping
    public String registerUser(
            @ModelAttribute("user") AppUser user
    ) {

        // Vérifier si username existe déjà
        if (appUserRepository.existsByUsername(user.getUsername())) {
            return "redirect:/register?error";
        }

        // Role par défaut
        Role defaultRole = roleRepository
                .findByName("ROLE_ACCUEIL")
                .orElseThrow();

        // Password encryption
        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

        // Enabled
        user.setEnabled(true);

        // Default role
        user.setRoles(Set.of(defaultRole));

        // Save user
        appUserRepository.save(user);

        return "redirect:/login?registered";
    }
}