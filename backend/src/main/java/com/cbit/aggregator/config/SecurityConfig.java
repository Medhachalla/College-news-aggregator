package com.cbit.aggregator.config; // <- change this if your package is different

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
        // Basic dev-friendly security: permit auth endpoints, protect admin/post write etc.
        http
                .csrf(csrf -> csrf.disable())                    // disabled for API testing (enable in prod)
                .userDetailsService(userDetailsService)          // register your custom UserDetailsService
                .httpBasic(Customizer.withDefaults())            // enable HTTP Basic (useful for curl testing)
        ;

        http.authorizeHttpRequests(auth -> auth
                // public auth endpoints
                .requestMatchers("/api/auth/**").permitAll()
                .requestMatchers("/api/follow/**").authenticated()

                // example admin-only endpoints
                .requestMatchers("/api/admin/**").hasRole("ADMIN")

                // only CONTRIBUTOR or ADMIN can create posts
                .requestMatchers(HttpMethod.POST, "/api/posts").hasAnyRole("CONTRIBUTOR", "ADMIN")

                // public GET endpoints (read-only)
                .requestMatchers(HttpMethod.GET, "/api/posts/**", "/api/clubs/**", "/api/alumni/**").permitAll()

                // follow/unfollow endpoints (must be authenticated)
                .requestMatchers("/api/user/**").authenticated()

                // any other /api/** require authentication
                .requestMatchers("/api/**").authenticated()

                // allow everything else (frontend static assets, etc.)
                .anyRequest().permitAll()
        );


        return http.build();
    }
}