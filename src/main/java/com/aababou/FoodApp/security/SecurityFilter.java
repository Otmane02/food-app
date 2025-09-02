package com.aababou.FoodApp.security;

import com.aababou.FoodApp.exceptions.CustomAccessDenialHandler;
import com.aababou.FoodApp.exceptions.CustomAuthenticationEntryPoint;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/*
author otman
    */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
@RequiredArgsConstructor
public class SecurityFilter {
     private final AuthFilter authFilter;
     private final CustomAccessDenialHandler  userDetailsService;
     private final CustomAuthenticationEntryPoint authenticationEntryPoint;

     @Bean

    public SecurityFilterChain securityFilterChain(HttpSecurity http, CustomAccessDenialHandler customAccessDenialHandler) throws Exception {
         http.csrf(AbstractHttpConfigurer::disable)
                 .cors(Customizer.withDefaults())
                 .exceptionHandling(ex->ex.accessDeniedHandler(customAccessDenialHandler).authenticationEntryPoint(authenticationEntryPoint))
                 .authorizeHttpRequests(req->
                         req.requestMatchers("/api/auth/**","/api/categories/**","/api/menu/**","/api/reviews/**").permitAll()
                                 .anyRequest().authenticated() )
                 .sessionManagement(mag->mag.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                 .addFilterBefore(authFilter, UsernamePasswordAuthenticationFilter.class);
         return http.build();

     }

     @Bean
    public PasswordEncoder passwordEncoder() {
         return new BCryptPasswordEncoder();
     }

     @Bean
    public AuthenticationManager authenticationManager( AuthenticationConfiguration authenticationConfiguration) throws Exception {
         return authenticationConfiguration.getAuthenticationManager();
     }

}
