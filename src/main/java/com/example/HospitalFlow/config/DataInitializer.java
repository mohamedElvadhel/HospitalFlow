package com.example.HospitalFlow.config;

import com.example.HospitalFlow.entity.AppUser;
import com.example.HospitalFlow.entity.Role;
import com.example.HospitalFlow.entity.ServiceHospitalier;
import com.example.HospitalFlow.repository.AppUserRepository;
import com.example.HospitalFlow.repository.RoleRepository;
import com.example.HospitalFlow.repository.ServiceHospitalierRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final RoleRepository roleRepository;
    private final AppUserRepository appUserRepository;
    private final ServiceHospitalierRepository serviceHospitalierRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    CommandLineRunner initData() {
        return args -> {
            Role adminRole = findOrCreateRole("ROLE_ADMIN");
            Role accueilRole = findOrCreateRole("ROLE_ACCUEIL");
            Role medecinRole = findOrCreateRole("ROLE_MEDECIN");

            createUserIfMissing("admin", "admin123", Set.of(adminRole));
            createUserIfMissing("accueil", "accueil123", Set.of(accueilRole));
            createUserIfMissing("medecin", "medecin123", Set.of(medecinRole));

            createServiceIfMissing("Urgence", "Service des urgences");
            createServiceIfMissing("Cardiologie", "Service de cardiologie");
            createServiceIfMissing("Pédiatrie", "Service de pédiatrie");
            createServiceIfMissing("Chirurgie", "Service de chirurgie");
            createServiceIfMissing("Médecine générale", "Service de médecine générale");
        };
    }

    private Role findOrCreateRole(String name) {
        return roleRepository.findByName(name)
                .orElseGet(() -> roleRepository.save(Role.builder().name(name).build()));
    }

    private void createUserIfMissing(String username, String rawPassword, Set<Role> roles) {
        if (!appUserRepository.existsByUsername(username)) {
            AppUser user = AppUser.builder()
                    .username(username)
                    .password(passwordEncoder.encode(rawPassword))
                    .enabled(true)
                    .roles(roles)
                    .build();

            appUserRepository.save(user);
        }
    }

    private void createServiceIfMissing(String nom, String description) {
        if (!serviceHospitalierRepository.existsByNom(nom)) {
            ServiceHospitalier service = ServiceHospitalier.builder()
                    .nom(nom)
                    .description(description)
                    .actif(true)
                    .build();

            serviceHospitalierRepository.save(service);
        }
    }
}
