package mx.taller.cuentas.service.impl;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import mx.taller.cuentas.api.model.Cuenta;
import mx.taller.cuentas.api.repository.CuentaRepository;
import mx.taller.cuentas.service.NumeroCuentaService;

/**
 * Material base del módulo 6: esqueleto vacío. Aquí van las anotaciones de
 * Mockito, los dobles de prueba y cada prueba, una a la vez y antes de su código.
 */

@ExtendWith(MockitoExtension.class)
class CuentaServiceImplTest {
 @Mock
    private CuentaRepository cuentaRepository;

    @Mock
    private NumeroCuentaService numeroCuentaService;

    @InjectMocks
    private CuentaServiceImpl cuentaService;

    @Test
    @DisplayName("P1: abrir crea y guarda una cuenta")
    void abrirCuenta() {

        when(numeroCuentaService.siguiente())
            .thenReturn("1000000000");

        when(cuentaRepository.save(any(Cuenta.class)))
            .thenAnswer(invocation -> {

                Cuenta cuenta = invocation.getArgument(0);

                cuenta.setId(1L);

                return cuenta;
            });

        Cuenta resultado = cuentaService.abrir(
            "Ana López", new BigDecimal("100.00"));

        assertAll(
            () -> assertEquals(1L, resultado.getId()),
            () -> assertEquals("1000000000", resultado.getNumero()),
            () -> assertEquals("Ana López", resultado.getNombre())
        );

        verify(numeroCuentaService).siguiente();
        verify(cuentaRepository).save(any(Cuenta.class));
    }
}
