package com.example.HospitalFlow.controller;

import com.example.HospitalFlow.entity.AppUser;
import com.example.HospitalFlow.entity.Role;
import com.example.HospitalFlow.repository.AppUserRepository;
import com.example.HospitalFlow.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@Controller
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final AppUserRepository appUserRepository;
    private final RoleRepository roleRepository;

    @GetMapping
    public String usersPage(Model model) {

        model.addAttribute(
                "users",
                appUserRepository.findAll()
        );

        model.addAttribute(
                "roles",
                roleRepository.findAll()
        );

        return "users/list";
    }

    @PostMapping("/{id}/role")
    public String updateRole(
            @PathVariable Long id,
            @RequestParam Long roleId
    ) {

        AppUser user = appUserRepository.findById(id)
                .orElseThrow();

        Role role = roleRepository.findById(roleId)
                .orElseThrow();

        user.setRoles(Set.of(role));

        appUserRepository.save(user);

        return "redirect:/users";
    }

    @GetMapping("/{id}/toggle")
    public String toggleUser(@PathVariable Long id) {

        AppUser user = appUserRepository.findById(id)
                .orElseThrow();

        user.setEnabled(!user.isEnabled());

        appUserRepository.save(user);

        return "redirect:/users";
    }
}