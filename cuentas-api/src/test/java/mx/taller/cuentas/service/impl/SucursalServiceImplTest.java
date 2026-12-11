package mx.taller.cuentas.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import mx.taller.cuentas.api.model.Sucursal;
import mx.taller.cuentas.api.repository.SucursalRepository;
import mx.taller.cuentas.api.exception.ClaveDuplicadaException;
import mx.taller.cuentas.api.exception.SucursalNoEncontradaException;

@ExtendWith(MockitoExtension.class)
class SucursalServiceImplTest {

    // Simulamos el repositorio
    @Mock
    private SucursalRepository sucursalRepository;

    // Servicio real que vamos a probar
    @InjectMocks
    private SucursalServiceImpl sucursalService;

    // P1: crear una sucursal correctamente
    @Test
    @DisplayName("Crear sucursal con clave nueva")
    void crearCorrectamente() {

        when(sucursalRepository.findByClave("SUC-001"))
            .thenReturn(Optional.empty());

        when(sucursalRepository.save(any(Sucursal.class)))
            .thenAnswer(invocation -> {
                Sucursal sucursal = invocation.getArgument(0);
                sucursal.setId(1L);
                return sucursal;
            });

        Sucursal resultado = sucursalService.crear(
            "SUC-001", "Sucursal Centro", "CDMX");

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("SUC-001", resultado.getClave());
        assertEquals("Sucursal Centro", resultado.getNombre());
        assertEquals("CDMX", resultado.getCiudad());

        verify(sucursalRepository).save(any(Sucursal.class));
    }

    // P2: impedir que se repita una clave
    @Test
    @DisplayName("Crear sucursal con clave repetida lanza excepcion")
    void crearClaveDuplicada() {

        Sucursal existente = new Sucursal(
            "SUC-001", "Sucursal Centro", "CDMX");

        when(sucursalRepository.findByClave("SUC-001"))
            .thenReturn(Optional.of(existente));

        assertThrows(ClaveDuplicadaException.class,
            () -> sucursalService.crear(
                "SUC-001", "Sucursal Norte", "CDMX"));

        // No debe guardar la sucursal duplicada
        verify(sucursalRepository, never())
            .save(any(Sucursal.class));
    }

    // P3: buscar una sucursal existente
    @Test
    @DisplayName("Buscar sucursal por ID existente")
    void buscarPorIdCorrecto() {

        Sucursal sucursal = new Sucursal(
            "SUC-001", "Sucursal Centro", "CDMX");

        sucursal.setId(1L);

        when(sucursalRepository.findById(1L))
            .thenReturn(Optional.of(sucursal));

        Sucursal resultado = sucursalService.buscarPorId(1L);

        assertSame(sucursal, resultado);
    }

    // P4: buscar una sucursal inexistente
    @Test
    @DisplayName("Buscar sucursal inexistente lanza excepcion")
    void buscarPorIdNoEncontrado() {

        when(sucursalRepository.findById(99L))
            .thenReturn(Optional.empty());

        assertThrows(SucursalNoEncontradaException.class,
            () -> sucursalService.buscarPorId(99L));
    }
}