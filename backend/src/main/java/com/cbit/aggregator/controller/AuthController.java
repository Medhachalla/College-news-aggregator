package com.cbit.aggregator.controller;

import com.cbit.aggregator.model.User;
import com.cbit.aggregator.service.UserService;
import com.cbit.aggregator.service.AuditService;
import com.cbit.aggregator.service.ValidationService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final AuthenticationManager authManager;
    private final AuditService audit;
    private final ValidationService validationService;

    public AuthController(UserService userService, AuthenticationManager authManager, AuditService audit, ValidationService validationService) {
        this.userService = userService;
        this.authManager = authManager;
        this.audit = audit;
        this.validationService = validationService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String,String> body) {
        try {
            String email = validationService.validateEmail(body.get("email"));
            String pw = validationService.validatePassword(body.get("password"));
            String name = validationService.validateName(body.getOrDefault("name", email));
            
            User u = userService.register(email, name, pw);
            audit.log("register", u.getId(), "registered " + email);
            return ResponseEntity.ok(Map.of("ok", true));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String,String> body, HttpServletRequest req) {
        String email = body.get("email");
        String pw = body.get("password");
        authManager.authenticate(new UsernamePasswordAuthenticationToken(email, pw));
        audit.log("login", email, "login from " + req.getRemoteAddr());
        return ResponseEntity.ok(Map.of("ok", true));
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletRequest req) {
        var s = req.getSession(false);
        if (s != null) s.invalidate();
        return ResponseEntity.ok(Map.of("ok", true));
    }

    @GetMapping("/csrf")
    public ResponseEntity<?> csrf(CsrfToken token) {
        return ResponseEntity.ok(Map.of("_csrf", token.getToken()));
    }
}
