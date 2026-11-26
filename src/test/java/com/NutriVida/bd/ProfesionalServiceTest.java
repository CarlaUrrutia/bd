package com.NutriVida.bd;

import com.NutriVida.bd.model.Profesional;
import com.NutriVida.bd.repository.ProfesionalRepository;
import com.NutriVida.bd.service.ProfesionalService;
import net.datafaker.Faker;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProfesionalServiceTest {

    @Mock
    private ProfesionalRepository profesionalRepository;

    @InjectMocks
    private ProfesionalService profesionalService;

    private final Faker faker = new Faker();
    private Profesional profesional;

    @BeforeEach
    void setUp() {
        profesional = new Profesional(
                1L,
                faker.name().firstName(),
                faker.name().lastName(),
                faker.job().field(),
                faker.internet().emailAddress()
        );
    }

    @Test
    void findAll_devuelveListaDeProfesionales() {
        when(profesionalRepository.findAll()).thenReturn(List.of(profesional));
        List<Profesional> resultado = profesionalService.findAll();
        assertEquals(1, resultado.size());
        verify(profesionalRepository).findAll();
    }

    @Test
    void findById_encontrado_devuelveProfesional() {
        when(profesionalRepository.findById(1L)).thenReturn(Optional.of(profesional));
        Optional<Profesional> resultado = profesionalService.findById(1L);
        assertTrue(resultado.isPresent());
    }

    @Test
    void findById_noEncontrado_devuelveVacio() {
        when(profesionalRepository.findById(99L)).thenReturn(Optional.empty());
        Optional<Profesional> resultado = profesionalService.findById(99L);
        assertFalse(resultado.isPresent());
    }

    @Test
    void save_guardaYDevuelveProfesional() {
        when(profesionalRepository.save(profesional)).thenReturn(profesional);
        Profesional guardado = profesionalService.save(profesional);
        assertNotNull(guardado);
        assertEquals(profesional.getEspecialidad(), guardado.getEspecialidad());
    }

    @Test
    void update_actualizaProfesional() {
        when(profesionalRepository.existsById(1L)).thenReturn(true);
        when(profesionalRepository.save(any(Profesional.class))).thenReturn(profesional);
        Profesional actualizado = profesionalService.update(1L, profesional);
        assertNotNull(actualizado);
        verify(profesionalRepository).save(profesional);
    }

    @Test
    void deleteById_invocaRepositorio() {
        when(profesionalRepository.existsById(1L)).thenReturn(true);
        doNothing().when(profesionalRepository).deleteById(1L);
        profesionalService.deleteById(1L);
        verify(profesionalRepository).deleteById(1L);
    }
}
