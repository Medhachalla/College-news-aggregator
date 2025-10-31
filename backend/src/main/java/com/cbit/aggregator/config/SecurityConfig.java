package com.cbit.aggregator.config;

import com.cbit.aggregator.security.CustomUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    private final CustomUserDetailsService userDetailsService;

    public SecurityConfig(CustomUserDetailsService userDetailsService) {
        this.userDetailsService = userDetailsService;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http.csrf(csrf -> csrf.disable());
        http.cors(Customizer.withDefaults());
        http.userDetailsService(userDetailsService);
        http.httpBasic(Customizer.withDefaults());

        http.authorizeHttpRequests(auth -> auth

            .requestMatchers("/api/auth/**").permitAll()
            .requestMatchers("/api/user/**").permitAll()
            .requestMatchers("/api/follow/**").permitAll()

            // ✅ allow posting without Spring Session (we validate in controller)
            .requestMatchers(HttpMethod.POST, "/api/posts").permitAll()

            // public reads
            .requestMatchers(HttpMethod.GET, "/api/**").permitAll()

            // fallback
            .anyRequest().permitAll()
        );

        return http.build();
    }
}

