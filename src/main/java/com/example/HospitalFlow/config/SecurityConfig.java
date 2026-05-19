package com.example.HospitalFlow.config;

import com.example.HospitalFlow.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final UserService userService;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .userDetailsService(userService)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/css/**", "/js/**", "/images/**", "/webjars/**").permitAll()

                        // Admin only
                        .requestMatchers("/users/**", "/services/**").hasRole("ADMIN")

                        // Accueil + Admin
                        .requestMatchers("/patients/new", "/patients/*/edit", "/patients/*/delete")
                        .hasAnyRole("ADMIN", "ACCUEIL")
                        .requestMatchers("/admissions/new", "/admissions/*/edit", "/admissions/*/delete")
                        .hasAnyRole("ADMIN", "ACCUEIL")

                        // Médecin + Admin
                        .requestMatchers("/queue/**").hasAnyRole("ADMIN", "MEDECIN")

                        // Triage accessible selon le scénario du projet
                        .requestMatchers("/triages/**").hasAnyRole("ADMIN", "ACCUEIL", "MEDECIN")

                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .defaultSuccessUrl("/dashboard", true)
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutSuccessUrl("/login?logout")
                        .permitAll()
                )
                .build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
