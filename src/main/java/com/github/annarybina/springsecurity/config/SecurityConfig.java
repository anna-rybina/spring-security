package com.github.annarybina.springsecurity.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(
        securedEnabled = true,   // для @Secured
        jsr250Enabled = true,    // для @RolesAllowed
        prePostEnabled = true    // для @PreAuthorize
)
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(authz -> authz
                        .requestMatchers("/products/public").permitAll()
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .defaultSuccessUrl("/products/secured", true)
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutSuccessUrl("/products/public")
                        .permitAll()
                );

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails reader = User.builder()
                .username("reader")
                .password(passwordEncoder().encode("reader"))
                .roles("READ")
                .build();

        UserDetails writer = User.builder()
                .username("writer")
                .password(passwordEncoder().encode("writer"))
                .roles("WRITE")
                .build();

        UserDetails deleter = User.builder()
                .username("deleter")
                .password(passwordEncoder().encode("deleter"))
                .roles("DELETE")
                .build();

        return new InMemoryUserDetailsManager(reader, writer, deleter);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}