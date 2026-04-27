package com.nursery.management.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.Customizer;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

        @Bean
        public PasswordEncoder passwordEncoder() {
                return new BCryptPasswordEncoder();
        }

        @Bean
        public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
                http
                                .csrf(csrf -> csrf.disable())
                                .authorizeHttpRequests(auth -> auth
                                                .requestMatchers("/api/plants/**")
                                                .hasAnyRole("ADMIN", "STAFF", "CUSTOMER")
                                                .requestMatchers("/api/sales/**")
                                                .hasAnyRole("ADMIN", "STAFF", "CUSTOMER")
                                                .requestMatchers("/api/customers/**").hasAnyRole("ADMIN", "STAFF")
                                                .requestMatchers("/shop").hasRole("CUSTOMER")
                                                .requestMatchers("/login", "/register", "/api/users/register",
                                                                "/h2-console/**", "/static/**",
                                                                "/css/**", "/js/**")
                                                .permitAll()
                                                .anyRequest().authenticated())
                                .formLogin(form -> form
                                                .loginPage("/login")
                                                .defaultSuccessUrl("/", true)
                                                .permitAll())
                                .logout(logout -> logout.permitAll())
                                .httpBasic(Customizer.withDefaults()); // For testing via API

                return http.build();
        }
}
