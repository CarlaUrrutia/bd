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
 * DataSeeder — puebla la base de datos automáticamente al arrancar el backend.
 *
 * Implementa CommandLineRunner, lo que significa que Spring Boot ejecuta
 * el método run() automáticamente después de iniciar la aplicación.
 *
 * Solo inserta datos si las tablas están vacías, evitando duplicados
 * en cada reinicio del servidor.
 *
 * Datos que inserta:
 * - 6 planes nutricionales en la tabla "servicio"
 * - 2 usuarios (admin/admin123 y user/user123) en la tabla "usuario"
 */
@Component
public class DataSeeder implements CommandLineRunner {

    // Repositorios para acceder a las tablas de MySQL
    private final ServicioRepository servicioRepository;
    private final UsuarioRepository usuarioRepository;
    // Encriptador de contraseñas con BCrypt
    private final PasswordEncoder passwordEncoder;

    // Constructor — Spring inyecta las dependencias automáticamente
    public DataSeeder(ServicioRepository servicioRepository,
                      UsuarioRepository usuarioRepository,
                      PasswordEncoder passwordEncoder) {
        this.servicioRepository = servicioRepository;
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Se ejecuta automáticamente al arrancar el backend.
     * Llama a los métodos de seed en orden.
     */
    @Override
    public void run(String... args) {
        seedServicios();
        seedUsuarios();
    }

    /**
     * Inserta los 6 planes nutricionales si la tabla servicio está vacía.
     * Si ya tiene datos, no hace nada (evita duplicados).
     */
    private void seedServicios() {
        if (servicioRepository.count() > 0) {
            return; // ya hay datos, no duplicar
        }

        // Crea la lista de planes nutricionales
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

        // Guarda todos los planes en MySQL de una sola vez
        servicioRepository.saveAll(planes);
        System.out.println(">>> DataSeeder: " + planes.size() + " planes insertados en la tabla servicio");
    }

    /**
     * Inserta los usuarios iniciales si la tabla usuario está vacía.
     * Las contraseñas se encriptan con BCrypt antes de guardarse —
     * nunca se almacenan en texto plano.
     */
    private void seedUsuarios() {
        if (usuarioRepository.count() > 0) {
            return; // ya hay datos, no duplicar
        }

        // Usuario administrador — puede hacer CRUD completo desde el Panel
        Usuario admin = new Usuario();
        admin.setUsername("admin");
        admin.setEmail("admin@nutrivida.cl");
        admin.setPasswordHash(passwordEncoder.encode("admin123")); // BCrypt encripta la contraseña
        admin.setRol("ADMIN");

        // Usuario normal — puede ver catálogo, comprar y ver su perfil
        Usuario user = new Usuario();
        user.setUsername("user");
        user.setEmail("user@nutrivida.cl");
        user.setPasswordHash(passwordEncoder.encode("user123")); // BCrypt encripta la contraseña
        user.setRol("USER");

        usuarioRepository.save(admin);
        usuarioRepository.save(user);
        System.out.println(">>> DataSeeder: usuarios admin y user insertados");
    }

    /**
     * Método auxiliar para crear un objeto Servicio con los datos dados.
     * El id_servicio se genera automáticamente por MySQL (AUTO_INCREMENT).
     */
    private Servicio crearServicio(String nombre, String descripcion, double precio) {
        Servicio s = new Servicio();
        s.setNombre(nombre);
        s.setDescripcion(descripcion);
        s.setPrecio(precio);
        return s;
    }
}
