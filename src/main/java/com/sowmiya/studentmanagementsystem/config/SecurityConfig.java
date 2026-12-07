
package com.sowmiya.studentmanagementsystem.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
            .authorizeHttpRequests(auth -> auth

                // Public pages
                .requestMatchers(
                    "/login.html",
                    "/error"
                ).permitAll()

                // Admin access only
                .requestMatchers(
                    "/",
                    "/index.html",
                    "/api/students/**"
                ).hasRole("ADMIN")

                // Student access only
                .requestMatchers(
                    "/student-dashboard.html",
                    "/api/student/**"
                ).hasRole("STUDENT")

                // All other requests require authentication
                .anyRequest().authenticated()
            )

            // Login configuration
            .formLogin(form -> form
                .loginPage("/login.html")
                .loginProcessingUrl("/login")
                .usernameParameter("username")
                .passwordParameter("password")

                .successHandler((request, response, authentication) -> {

                    boolean isStudent = authentication.getAuthorities()
                            .stream()
                            .anyMatch(authority ->
                                authority.getAuthority()
                                    .equals("ROLE_STUDENT"));

                    if (isStudent) {
                        response.sendRedirect(
                            "/student-dashboard.html");
                    } else {
                        response.sendRedirect("/");
                    }
                })

                .failureUrl("/login.html?error=true")
                .permitAll()
            )

            // Logout configuration
            .logout(logout -> logout
                .logoutSuccessUrl("/login.html?logout=true")
                .permitAll()
            );

        return http.build();
    }
}
