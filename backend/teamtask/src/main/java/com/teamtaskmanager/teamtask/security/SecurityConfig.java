package com.teamtaskmanager.teamtask.security;

import com.teamtaskmanager.teamtask.security.CustomUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
public class SecurityConfig {

    /* ================= PASSWORD ENCODER ================= */

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /* ================= AUTH PROVIDER ================= */

    @Bean
    public AuthenticationProvider authenticationProvider(
            CustomUserDetailsService userDetailsService,
            PasswordEncoder passwordEncoder) {

        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder);
        return provider;
    }

    

    /* ================= SECURITY FILTER ================= */

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            AuthenticationProvider authenticationProvider) throws Exception {

        http
            // Enable CORS & disable CSRF for REST APIs
            .cors(Customizer.withDefaults())
            .csrf(csrf -> csrf.disable())

            // Use DB-based authentication
            .authenticationProvider(authenticationProvider)

            // Authorization rules
            .authorizeHttpRequests(auth -> auth
                // PUBLIC endpoints
                .requestMatchers("/api/users/**").permitAll()

                // SECURED APIs
                .requestMatchers("/api/**").authenticated()

                // Everything else
                .anyRequest().permitAll()
            )

            // Basic authentication for APIs
            .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}
