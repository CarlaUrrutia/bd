package com.NutriVida.bd.security;

import com.NutriVida.bd.model.Usuario;
import com.NutriVida.bd.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * UserDetailsServiceImpl — carga los datos del usuario desde MySQL.
 *
 * Spring Security necesita este servicio para autenticar usuarios.
 * Cuando alguien hace login, Spring llama a loadUserByUsername()
 * para obtener los datos del usuario y verificar la contraseña.
 *
 * También es usado por JwtAuthenticationFilter para cargar el usuario
 * al validar el token JWT en cada petición.
 */
@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    // Repositorio para buscar usuarios en la tabla "usuario" de MySQL
    @Autowired
    private UsuarioRepository usuarioRepository;

    /**
     * Busca el usuario en MySQL por su username.
     * Devuelve un objeto UserDetails que Spring Security usa para:
     * - Verificar la contraseña (BCrypt)
     * - Conocer los roles del usuario (ROLE_USER o ROLE_ADMIN)
     *
     * @param username el nombre de usuario que viene del login
     * @return UserDetails con username, password encriptado y roles
     * @throws UsernameNotFoundException si el usuario no existe en MySQL
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Buscar el usuario en la BD por su username
        Optional<Usuario> usuarioOpt = usuarioRepository.findByUsername(username);

        // Si no existe, lanzar excepción — Spring Security lo convierte en 401
        if (usuarioOpt.isEmpty()) {
            throw new UsernameNotFoundException("Usuario no encontrado: " + username);
        }

        Usuario usuario = usuarioOpt.get();

        // Construir el objeto UserDetails con los datos del usuario
        // .roles() agrega el prefijo ROLE_ automáticamente:
        //   "ADMIN" → "ROLE_ADMIN"
        //   "USER"  → "ROLE_USER"
        return User.withUsername(usuario.getUsername())
                .password(usuario.getPasswordHash()) // contraseña encriptada con BCrypt
                .roles(usuario.getRol())              // rol desde la BD: "ADMIN" o "USER"
                .build();
    }
}
