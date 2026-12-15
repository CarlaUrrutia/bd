package com.NutriVida.bd.config;

import com.NutriVida.bd.model.Cliente;
import com.NutriVida.bd.model.Profesional;
import com.NutriVida.bd.model.Servicio;
import com.NutriVida.bd.model.Usuario;
import com.NutriVida.bd.repository.ClienteRepository;
import com.NutriVida.bd.repository.ProfesionalRepository;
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
 * - 3 nutricionistas iniciales en la tabla "profesional"
 * - 5 usuarios (admin, user, juan, maria y pedro) en la tabla "usuario"
 * - 4 fichas de cliente demo vinculadas a user, juan, maria y pedro
 */
@Component
public class DataSeeder implements CommandLineRunner {

    // Repositorios para acceder a las tablas de MySQL
    private final ServicioRepository servicioRepository;
    private final UsuarioRepository usuarioRepository;
    private final ProfesionalRepository profesionalRepository;
    private final ClienteRepository clienteRepository;
    // Encriptador de contraseñas con BCrypt
    private final PasswordEncoder passwordEncoder;

    // Constructor — Spring inyecta las dependencias automáticamente
    public DataSeeder(ServicioRepository servicioRepository,
                      UsuarioRepository usuarioRepository,
                      ProfesionalRepository profesionalRepository,
                      ClienteRepository clienteRepository,
                      PasswordEncoder passwordEncoder) {
        this.servicioRepository = servicioRepository;
        this.usuarioRepository = usuarioRepository;
        this.profesionalRepository = profesionalRepository;
        this.clienteRepository = clienteRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Se ejecuta automáticamente al arrancar el backend.
     * Llama a los métodos de seed en orden.
     */
    @Override
    public void run(String... args) {
        seedServicios();
        seedProfesionales();
        seedUsuarios();
        seedClienteDemo();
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
        crearUsuarioSiNoExiste("admin", "admin@nutrivida.cl", "admin123", "ADMIN");
        crearUsuarioSiNoExiste("user",  "user@nutrivida.cl",  "user123",  "USER");
        crearUsuarioSiNoExiste("juan",  "juan.perez@gmail.com",    "juan123",  "USER");
        crearUsuarioSiNoExiste("maria", "maria.lopez@gmail.com",   "maria123", "USER");
        crearUsuarioSiNoExiste("pedro", "pedro.sanchez@gmail.com", "pedro123", "USER");
    }

    private void crearUsuarioSiNoExiste(String username, String email, String rawPassword, String rol) {
        if (usuarioRepository.findByUsername(username).isPresent()) {
            return;
        }
        Usuario u = new Usuario();
        u.setUsername(username);
        u.setEmail(email);
        u.setPasswordHash(passwordEncoder.encode(rawPassword));
        u.setRol(rol);
        usuarioRepository.save(u);
    }

    private void seedProfesionales() {
        if (profesionalRepository.count() > 0) {
            return;
        }
        List<Profesional> profesionales = List.of(
            new Profesional(null, "Ana", "García", "Nutrición Clínica", "ana.garcia@nutrivida.cl"),
            new Profesional(null, "Carlos", "Martínez", "Nutrición Deportiva", "carlos.martinez@nutrivida.cl"),
            new Profesional(null, "Laura", "Rodríguez", "Nutrición Pediátrica", "laura.rodriguez@nutrivida.cl")
        );
        profesionalRepository.saveAll(profesionales);
        System.out.println(">>> DataSeeder: " + profesionales.size() + " profesionales insertados");
    }

    private void seedClienteDemo() {
        crearClienteSiNoExiste("user",  "Paciente", "Demo",    "user@nutrivida.cl",       "12345678-9", "1998-05-15", "peso");
        crearClienteSiNoExiste("juan",  "Juan",     "Pérez",   "juan.perez@gmail.com",    "18456789-2", "1995-03-10", "peso");
        crearClienteSiNoExiste("maria", "María",    "López",   "maria.lopez@gmail.com",   "19234567-8", "1992-07-22", "metabolico");
        crearClienteSiNoExiste("pedro", "Pedro",    "Sánchez", "pedro.sanchez@gmail.com", "17654321-K", "1990-11-05", "deportivo");
    }

    private void crearClienteSiNoExiste(String username, String nombre, String apellido, String email,
                                        String rut, String fechaNacimiento, String objetivo) {
        if (clienteRepository.findByUsername(username).isPresent()) {
            return;
        }
        Cliente c = clienteRepository.findByEmail(email).orElseGet(Cliente::new);
        c.setUsername(username);
        c.setNombre(nombre);
        c.setApellido(apellido);
        c.setEmail(email);
        if (c.getRut() == null) c.setRut(rut);
        if (c.getFechaNacimiento() == null) c.setFechaNacimiento(fechaNacimiento);
        if (c.getObjetivo() == null) c.setObjetivo(objetivo);
        clienteRepository.save(c);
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
