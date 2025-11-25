package com.example.backend_app2.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())

                // CORS mới
                .cors(cors -> {})

                // Cho phép OPTIONS preflight
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        .anyRequest().authenticated()
                )

                // Resource Server với JWT (cú pháp mới, không deprecated)
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(jwt -> {}) // lambda empty đủ để kích hoạt JWT decoder
                );

        return http.build();
    }
}
