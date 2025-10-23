package com.cbit.aggregator.config;


import java.util.Arrays;
 
import org.springframework.context.annotation.Bean; 
import org.springframework.context.annotation.Configuration; 
import org.springframework.security.web.header.HeaderWriter;
import org.springframework.security.web.header.HeaderWriterFilter;
import org.springframework.security.web.header.writers.StaticHeadersWriter;

/**
 * Configuration for comprehensive security headers
 */
@Configuration
public class SecurityHeadersConfig {

    @Bean
    public HeaderWriterFilter headerWriterFilter() {
        HeaderWriter[] writers = new HeaderWriter[] {
            new StaticHeadersWriter("X-Content-Type-Options", "nosniff"),
            new StaticHeadersWriter("X-Frame-Options", "DENY"),
            new StaticHeadersWriter("X-XSS-Protection", "1; mode=block"),
            new StaticHeadersWriter("Referrer-Policy", "strict-origin-when-cross-origin"),
            new StaticHeadersWriter("Content-Security-Policy", "default-src 'self'; script-src 'self' 'unsafe-inline'; style-src 'self' 'unsafe-inline'"),
            new StaticHeadersWriter("Strict-Transport-Security", "max-age=31536000; includeSubDomains; preload"),
            new StaticHeadersWriter("Permissions-Policy", "geolocation=(), microphone=(), camera=()")
        };
    
        return new HeaderWriterFilter(Arrays.asList(writers));
    }
}
