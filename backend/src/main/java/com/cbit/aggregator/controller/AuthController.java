package com.cbit.aggregator.controller;

import com.cbit.aggregator.dto.AuthRequest;
import com.cbit.aggregator.dto.AuthResponse;
import com.cbit.aggregator.model.User;
import com.cbit.aggregator.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AuthRequest req) {
        try {
            User created = userService.register(
                    req.getEmail(),
                    req.getPassword(),
                    req.getName(),
                    req.getRoles()
            );

            return ResponseEntity.ok(
                    new AuthResponse(
                            created.getId(),
                            created.getEmail(),
                            created.getName(),
                            created.getRoles(),
                            created.getOwnerId(),
                            created.getOwnerType()
                    )
            );

        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("internal error");
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest req) {
        if (req.getEmail() == null || req.getPassword() == null) {
            return ResponseEntity.badRequest().body("email & password required");
        }

        User user = userService.findByEmail(req.getEmail().trim().toLowerCase());
        if (user == null)
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("invalid credentials");

        // ✅ Return ownerId & ownerType in login response too
        return ResponseEntity.ok(
                new AuthResponse(
                        user.getId(),
                        user.getEmail(),
                        user.getName(),
                        user.getRoles(),
                        user.getOwnerId(),
                        user.getOwnerType()
                )
        );
    }
}
