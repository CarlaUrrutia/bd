package com.NutriVida.bd;

import com.NutriVida.bd.model.Cliente;
import com.NutriVida.bd.repository.ClienteRepository;
import com.NutriVida.bd.service.ClienteService;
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
class ClienteServiceTest {

    @Mock
    private ClienteRepository clienteRepository;

    @InjectMocks
    private ClienteService clienteService;

    private final Faker faker = new Faker();
    private Cliente cliente;

    @BeforeEach
    void setUp() {
        cliente = new Cliente(
                1L,
                faker.name().firstName(),
                faker.name().lastName(),
                faker.internet().emailAddress(),
                1L
        );
    }

    @Test
    void findAll_devuelveListaDeClientes() {
        when(clienteRepository.findAll()).thenReturn(List.of(cliente));
        List<Cliente> resultado = clienteService.findAll();
        assertEquals(1, resultado.size());
        verify(clienteRepository).findAll();
    }

    @Test
    void findById_encontrado_devuelveCliente() {
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));
        Optional<Cliente> resultado = clienteService.findById(1L);
        assertTrue(resultado.isPresent());
        assertEquals(cliente.getEmail(), resultado.get().getEmail());
    }

    @Test
    void findById_noEncontrado_devuelveVacio() {
        when(clienteRepository.findById(99L)).thenReturn(Optional.empty());
        Optional<Cliente> resultado = clienteService.findById(99L);
        assertFalse(resultado.isPresent());
    }

    @Test
    void save_guardaYDevuelveCliente() {
        when(clienteRepository.save(cliente)).thenReturn(cliente);
        Cliente guardado = clienteService.save(cliente);
        assertNotNull(guardado);
        assertEquals(cliente.getNombre(), guardado.getNombre());
    }

    @Test
    void update_actualizaCliente() {
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));
        when(clienteRepository.save(any(Cliente.class))).thenReturn(cliente);
        Cliente actualizado = clienteService.update(1L, cliente);
        assertNotNull(actualizado);
        verify(clienteRepository).save(cliente);
    }

    @Test
    void deleteById_invocaRepositorio() {
        when(clienteRepository.existsById(1L)).thenReturn(true);
        doNothing().when(clienteRepository).deleteById(1L);
        clienteService.deleteById(1L);
        verify(clienteRepository).deleteById(1L);
    }
}
