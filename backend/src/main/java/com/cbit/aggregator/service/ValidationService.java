package com.cbit.aggregator.service;

import com.cbit.aggregator.exception.CustomExceptions;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.regex.Pattern;

/**
 * Input validation and sanitization service
 */
@Service
public class ValidationService {
    
    // Email validation pattern
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
        "^[A-Za-z0-9+_.-]+@([A-Za-z0-9.-]+\\.[A-Za-z]{2,})$"
    );
    
    // HTML tag pattern for sanitization
    private static final Pattern HTML_PATTERN = Pattern.compile("<[^>]*>");
    
    /**
     * Validate and sanitize email
     */
    public String validateEmail(String email) {
        if (!StringUtils.hasText(email)) {
            throw new CustomExceptions.ValidationException("Email is required");
        }
        
        email = email.trim().toLowerCase();
        
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new CustomExceptions.ValidationException("Invalid email format");
        }
        
        if (email.length() > 100) {
            throw new CustomExceptions.ValidationException("Email too long");
        }
        
        return email;
    }
    
    /**
     * Validate and sanitize password
     */
    public String validatePassword(String password) {
        if (!StringUtils.hasText(password)) {
            throw new CustomExceptions.ValidationException("Password is required");
        }
        
        if (password.length() < 8) {
            throw new CustomExceptions.ValidationException("Password must be at least 8 characters");
        }
        
        if (password.length() > 128) {
            throw new CustomExceptions.ValidationException("Password too long");
        }
        
        // Check for at least one letter and one number
        if (!password.matches(".*[A-Za-z].*") || !password.matches(".*[0-9].*")) {
            throw new CustomExceptions.ValidationException("Password must contain at least one letter and one number");
        }
        
        return password;
    }
    
    /**
     * Validate and sanitize name
     */
    public String validateName(String name) {
        if (!StringUtils.hasText(name)) {
            throw new CustomExceptions.ValidationException("Name is required");
        }
        
        name = sanitizeHtml(name.trim());
        
        if (name.length() < 2) {
            throw new CustomExceptions.ValidationException("Name must be at least 2 characters");
        }
        
        if (name.length() > 100) {
            throw new CustomExceptions.ValidationException("Name too long");
        }
        
        // Check for valid characters (letters, spaces, hyphens, apostrophes)
        if (!name.matches("^[A-Za-z\\s\\-'\\u00C0-\\u017F]+$")) {
            throw new CustomExceptions.ValidationException("Name contains invalid characters");
        }
        
        return name;
    }
    
    /**
     * Validate and sanitize text content (posts, descriptions, etc.)
     */
    public String validateTextContent(String content, String fieldName) {
        if (!StringUtils.hasText(content)) {
            throw new CustomExceptions.ValidationException(fieldName + " is required");
        }
        
        content = sanitizeHtml(content.trim());
        
        if (content.length() > 5000) {
            throw new CustomExceptions.ValidationException(fieldName + " too long (max 5000 characters)");
        }
        
        return content;
    }
    
    /**
     * Sanitize HTML content to prevent XSS attacks
     */
    public String sanitizeHtml(String input) {
        if (input == null) return null;
        
        // Remove HTML tags
        String sanitized = HTML_PATTERN.matcher(input).replaceAll("");
        
        // Escape special characters
        sanitized = sanitized.replace("&", "&amp;")
                           .replace("<", "&lt;")
                           .replace(">", "&gt;")
                           .replace("\"", "&quot;")
                           .replace("'", "&#x27;");
        
        return sanitized;
    }
    
    /**
     * Validate club categories
     */
    public void validateCategories(java.util.List<String> categories) {
        if (categories == null || categories.isEmpty()) {
            throw new CustomExceptions.ValidationException("At least one category is required");
        }
        
        if (categories.size() > 10) {
            throw new CustomExceptions.ValidationException("Too many categories (max 10)");
        }
        
        for (String category : categories) {
            if (!StringUtils.hasText(category)) {
                throw new CustomExceptions.ValidationException("Category cannot be empty");
            }
            
            if (category.length() > 50) {
                throw new CustomExceptions.ValidationException("Category too long (max 50 characters)");
            }
        }
    }
}
