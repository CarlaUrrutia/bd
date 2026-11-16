package com.NutriVida.bd.security;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    // Usuario de demo en memoria. Para producción, reemplazar por consulta a BD.
    private static final String DEMO_USER = "admin";
    private static final String DEMO_PASS = new BCryptPasswordEncoder().encode("admin123");

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        if (!DEMO_USER.equals(username)) {
            throw new UsernameNotFoundException("Usuario no encontrado: " + username);
        }
        return new User(DEMO_USER, DEMO_PASS, Collections.emptyList());
    }
}
