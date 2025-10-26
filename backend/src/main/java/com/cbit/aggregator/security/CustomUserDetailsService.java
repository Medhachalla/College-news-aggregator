package com.cbit.aggregator.security;

import com.cbit.aggregator.model.User;
import com.cbit.aggregator.repository.UserRepository;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

/**
 * Loads UserDetails for Spring Security.
 * This implementation is defensive: it supports both
 * - User.getRoles() returning a Set<Role> (Role has getName())
 * - or User.getRoles() returning a Set<String>
 *
 * Adjust the role handling if your model differs.
 */
@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepo;

    public CustomUserDetailsService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String usernameOrEmail) throws UsernameNotFoundException {
        // your project looks up users by email — adjust if you use username
        User user = userRepo.findByEmail(usernameOrEmail).orElseThrow(
                () -> new UsernameNotFoundException("User not found: " + usernameOrEmail)
        );

        Collection<GrantedAuthority> authorities = mapRolesToAuthorities(user);

        // Use Spring Security's User implementation for UserDetails
        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getPassword(),
                authorities
        );
    }

    private Collection<GrantedAuthority> mapRolesToAuthorities(User user) {
        Set<GrantedAuthority> auths = new HashSet<>();

        if (user == null) return auths;

        // defensive: handle different possible role representations
        Object rolesObj = null;
        try {
            // try calling getRoles() if exists
            rolesObj = user.getClass().getMethod("getRoles").invoke(user);
        } catch (Exception ignored) {
            // if user doesn't have getRoles(), leave rolesObj null
        }

        if (rolesObj instanceof Iterable) {
            for (Object r : (Iterable<?>) rolesObj) {
                if (r == null) continue;
                // If role is a string (e.g. "ADMIN")
                if (r instanceof String) {
                    String rn = ((String) r).trim();
                    if (!rn.isEmpty()) auths.add(new SimpleGrantedAuthority("ROLE_" + rn.toUpperCase()));
                } else {
                    // try to call getName() on the role object (common pattern)
                    try {
                        Object name = r.getClass().getMethod("getName").invoke(r);
                        if (name != null) {
                            String rn = name.toString().trim();
                            if (!rn.isEmpty()) auths.add(new SimpleGrantedAuthority("ROLE_" + rn.toUpperCase()));
                        }
                    } catch (Exception e) {
                        // fallback: use toString()
                        String rn = r.toString().trim();
                        if (!rn.isEmpty()) auths.add(new SimpleGrantedAuthority("ROLE_" + rn.toUpperCase()));
                    }
                }
            }
        }

        return auths;
    }
}