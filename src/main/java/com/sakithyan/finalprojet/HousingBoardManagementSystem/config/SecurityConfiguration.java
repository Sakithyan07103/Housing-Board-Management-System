package com.sakithyan.finalprojet.HousingBoardManagementSystem.config;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.service.serviceImpl.MyResidentDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

    @Autowired
    MyResidentDetailService myResidentDetailService;

    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(myResidentDetailService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        // allow signup without authentication
                        .requestMatchers(HttpMethod.POST, "/resident").permitAll()

                        // protect resident endpoints
                        .requestMatchers(HttpMethod.GET, "/resident").permitAll()
                        .requestMatchers(HttpMethod.PUT, "/resident").authenticated()
                        .requestMatchers(HttpMethod.PUT, "/resident/**").authenticated()
                        .requestMatchers(HttpMethod.DELETE, "/resident").authenticated()

                        // protect flat endpoints
                        .requestMatchers(HttpMethod.GET, "/flat").permitAll()
                        .requestMatchers(HttpMethod.POST, "/flat").authenticated()
                        .requestMatchers(HttpMethod.PUT, "/flat/**").authenticated()
                        .requestMatchers(HttpMethod.DELETE, "/flat/**").authenticated()

                        // any other endpoints (if any) are open
                        .anyRequest().permitAll()
                )
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    @Bean
    public AuthenticationManager authManager(HttpSecurity http) throws Exception {
        return http.getSharedObject(AuthenticationManagerBuilder.class)
                .userDetailsService(myResidentDetailService)
                .passwordEncoder(passwordEncoder())
                .and()
                .build();
    }
}