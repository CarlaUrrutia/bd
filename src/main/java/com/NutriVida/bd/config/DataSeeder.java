package com.NutriVida.bd.config;

import com.NutriVida.bd.model.Servicio;
import com.NutriVida.bd.model.Usuario;
import com.NutriVida.bd.repository.ServicioRepository;
import com.NutriVida.bd.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Puebla la base de datos con los planes y usuarios iniciales
 * SOLO si las tablas están vacías. Se ejecuta en cada arranque,
 * sin duplicar datos.
 */
@Component
public class DataSeeder implements CommandLineRunner {

    private final ServicioRepository servicioRepository;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(ServicioRepository servicioRepository,
                      UsuarioRepository usuarioRepository,
                      PasswordEncoder passwordEncoder) {
        this.servicioRepository = servicioRepository;
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        seedServicios();
        seedUsuarios();
    }

    private void seedServicios() {
        if (servicioRepository.count() > 0) {
            return; // ya hay datos, no duplicar
        }

        List<Servicio> planes = List.of(
            crearServicio("Pérdida de Peso",
                "Evaluación nutricional completa con pauta alimentaria personalizada y medición de pliegues cutáneos para alcanzar tu peso ideal de forma saludable.",
                25000.0),
            crearServicio("Control Metabólico",
                "Plan orientado al manejo de enfermedades metabólicas como diabetes, hipertensión o colesterol alto, con seguimiento continuo y ajustes periódicos.",
                30000.0),
            crearServicio("Nutrición Deportiva",
                "Diseñado para deportistas que buscan mejorar su rendimiento, optimizar la recuperación muscular y alcanzar su composición corporal ideal.",
                28000.0),
            crearServicio("Nutrición Gestacional",
                "Acompañamiento nutricional durante el embarazo y lactancia para asegurar el bienestar de la madre y el desarrollo óptimo del bebé.",
                40000.0),
            crearServicio("Plan Adulto Mayor",
                "Alimentación adaptada a las necesidades del adulto mayor, favoreciendo la masa muscular, la salud ósea y la calidad de vida en esta etapa.",
                35000.0),
            crearServicio("Trastornos de la Conducta Alimentaria",
                "Abordaje especializado y empático para personas con anorexia, bulimia u otros TCA, trabajando en conjunto con un equipo multidisciplinario.",
                35000.0)
        );

        servicioRepository.saveAll(planes);
        System.out.println(">>> DataSeeder: " + planes.size() + " planes insertados en la tabla servicio");
    }

    private void seedUsuarios() {
        if (usuarioRepository.count() > 0) {
            return; // ya hay datos, no duplicar
        }

        Usuario admin = new Usuario();
        admin.setUsername("admin");
        admin.setEmail("admin@nutrivida.cl");
        admin.setPasswordHash(passwordEncoder.encode("admin123"));
        admin.setRol("ADMIN");

        Usuario user = new Usuario();
        user.setUsername("user");
        user.setEmail("user@nutrivida.cl");
        user.setPasswordHash(passwordEncoder.encode("user123"));
        user.setRol("USER");

        usuarioRepository.save(admin);
        usuarioRepository.save(user);
        System.out.println(">>> DataSeeder: usuarios admin y user insertados");
    }

    private Servicio crearServicio(String nombre, String descripcion, double precio) {
        Servicio s = new Servicio();
        s.setNombre(nombre);
        s.setDescripcion(descripcion);
        s.setPrecio(precio);
        return s;
    }
}
