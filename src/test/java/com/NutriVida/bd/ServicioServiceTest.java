package com.NutriVida.bd;

import com.NutriVida.bd.model.Servicio;
import com.NutriVida.bd.repository.ServicioRepository;
import com.NutriVida.bd.service.ServicioService;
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
class ServicioServiceTest {

    @Mock
    private ServicioRepository servicioRepository;

    @InjectMocks
    private ServicioService servicioService;

    private final Faker faker = new Faker();
    private Servicio servicio;

    @BeforeEach
    void setUp() {
        servicio = new Servicio(
                1L,
                faker.commerce().productName(),
                faker.lorem().sentence(),
                faker.number().randomDouble(2, 500, 5000)
        );
    }

    @Test
    void findAll_devuelveListaDeServicios() {
        when(servicioRepository.findAll()).thenReturn(List.of(servicio));
        List<Servicio> resultado = servicioService.findAll();
        assertEquals(1, resultado.size());
        verify(servicioRepository).findAll();
    }

    @Test
    void findById_encontrado_devuelveServicio() {
        when(servicioRepository.findById(1L)).thenReturn(Optional.of(servicio));
        Optional<Servicio> resultado = servicioService.findById(1L);
        assertTrue(resultado.isPresent());
        assertEquals(servicio.getNombre(), resultado.get().getNombre());
    }

    @Test
    void findById_noEncontrado_devuelveVacio() {
        when(servicioRepository.findById(99L)).thenReturn(Optional.empty());
        Optional<Servicio> resultado = servicioService.findById(99L);
        assertFalse(resultado.isPresent());
    }

    @Test
    void save_guardaYDevuelveServicio() {
        when(servicioRepository.save(servicio)).thenReturn(servicio);
        Servicio guardado = servicioService.save(servicio);
        assertNotNull(guardado);
        assertEquals(servicio.getPrecio(), guardado.getPrecio());
    }

    @Test
    void update_actualizaServicio() {
        when(servicioRepository.existsById(1L)).thenReturn(true);
        when(servicioRepository.save(any(Servicio.class))).thenReturn(servicio);
        Servicio actualizado = servicioService.update(1L, servicio);
        assertNotNull(actualizado);
        verify(servicioRepository).save(servicio);
    }

    @Test
    void deleteById_invocaRepositorio() {
        when(servicioRepository.existsById(1L)).thenReturn(true);
        doNothing().when(servicioRepository).deleteById(1L);
        servicioService.deleteById(1L);
        verify(servicioRepository).deleteById(1L);
    }
}
