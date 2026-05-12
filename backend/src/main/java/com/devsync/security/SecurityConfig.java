package com.devsync.security;

import lombok.RequiredArgsConstructor;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.http.HttpMethod;

import org.springframework.security.authentication.AuthenticationManager;

import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;

import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthFilter jwtAuthFilter;

    @Bean
    public SecurityFilterChain filterChain(
            HttpSecurity http) throws Exception {

        http

                // ENABLE CORS
                .cors(cors -> {
                })

                // DISABLE CSRF
                .csrf(csrf -> csrf.disable())

                // JWT STATELESS
                .sessionManagement(session -> session.sessionCreationPolicy(
                        SessionCreationPolicy.STATELESS))

                // API ACCESS
                .authorizeHttpRequests(auth -> auth

                        // ALLOW PREFLIGHT REQUESTS
                        .requestMatchers(
                                HttpMethod.OPTIONS,
                                "/**")
                        .permitAll()

                        // PUBLIC APIs
                        .requestMatchers("/api/auth/**")
                        .permitAll()

                        .requestMatchers("/api/task/**")
                        .permitAll()

                        .requestMatchers("/chat/**")
                        .permitAll()

                        // PROTECTED APIs
                        .requestMatchers("/api/team/**")
                        .authenticated()

                        .requestMatchers("/api/project/**")
                        .authenticated()

                        .requestMatchers("/api/kanban/**")
                        .authenticated()

                        // EVERYTHING ELSE
                        .anyRequest()
                        .permitAll())

                // JWT FILTER
                .addFilterBefore(
                        jwtAuthFilter,
                        UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    // PASSWORD ENCODER
    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();
    }

    // AUTH MANAGER
    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config)
            throws Exception {

        return config.getAuthenticationManager();
    }
}