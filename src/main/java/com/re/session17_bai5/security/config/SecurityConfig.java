package com.re.session17_bai5.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf().disable()
                .authorizeHttpRequests()
                .requestMatchers("/api/admin/**").hasRole("ADMIN")
                .requestMatchers("/api/moderator/**").hasRole("GAME_MODERATOR")
                .requestMatchers("/api/games/**", "/api/profile/**").hasAnyRole("PLAYER","GAME_MODERATOR","ADMIN")
                .anyRequest().authenticated()
                .and()
                .httpBasic();

        return http.build();
    }
}
