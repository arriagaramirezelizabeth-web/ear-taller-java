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

import java.util.Optional;
import mx.taller.cuentas.api.exception.CuentaNoEncontradaException;
import java.util.List;
import mx.taller.cuentas.api.exception.CuentaConSaldoException;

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

    //Prueba 1 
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
    //Prueba 2
    @Test
    @DisplayName("P2: consultar devuelve una cuenta existente")
    void consultarCuentaExistente() {

        Cuenta cuenta = new Cuenta(
            "1000000000",
            "Ana López",
         new BigDecimal("100.00")
     );

        cuenta.setId(1L);

        when(cuentaRepository.findById(1L))
        .thenReturn(Optional.of(cuenta));

        Cuenta resultado = cuentaService.consultar(1L);
        assertSame(cuenta, resultado);
    }
    //PRUEBA 3 
    @Test
    @DisplayName("P3: consultar una cuenta inexistente lanza excepción")
    void consultarCuentaInexistente() {

        when(cuentaRepository.findById(99L))
            .thenReturn(Optional.empty());
            //Aquí utilizamos Optional.empty() para simular que el repositorio no encontró ninguna cuenta con el ID 99.

        assertThrows(CuentaNoEncontradaException.class,
            () -> cuentaService.consultar(99L));
    }
    //Prueba 4 
    @Test
    @DisplayName("P4: listar devuelve todas las cuentas")
    void listarCuentas() {

        Cuenta cuenta1 = new Cuenta(
            "1000000000",
            "Ana López",
            new BigDecimal("100.00")
        );

        Cuenta cuenta2 = new Cuenta(
            "1000000001",
            "Bea Ruiz",
            new BigDecimal("0.00")
        );

        when(cuentaRepository.findAll())
            .thenReturn(List.of(cuenta1, cuenta2));
            List<Cuenta> resultado = cuentaService.listar();
        assertEquals(2, resultado.size());
    }
    //Prueba 5 
    @Test
    @DisplayName("P5: actualizar una cuenta inexistente lanza excepción")
    void actualizarCuentaInexistente() {

        when(cuentaRepository.findById(99L))
            .thenReturn(Optional.empty());
        assertThrows(CuentaNoEncontradaException.class,
            () -> cuentaService.actualizarTitular(
                99L, "Ana María López"));
                //verify(..., never())	Comprueba que nunca se llamó al método.
        verify(cuentaRepository, never())
            .save(any(Cuenta.class));
    }
    //Prueba 6
    @Test
    @DisplayName("P6: actualizar titular cambia el nombre y guarda la cuenta")
    void actualizarCuentaExistente() {

        Cuenta cuenta = new Cuenta(
            "1000000000",
            "Rocio Juarez",
            new BigDecimal("100.00")
        );

        cuenta.setId(1L);
        //findById(1L) Simula encontrar una cuenta existente.
        when(cuentaRepository.findById(1L))
            .thenReturn(Optional.of(cuenta));

        when(cuentaRepository.save(cuenta))
            .thenReturn(cuenta);

        Cuenta resultado = cuentaService.actualizarTitular(
            1L, "Rocio Maria Juarez");

        assertEquals("Rocio Maria Juarez", resultado.getNombre());

        verify(cuentaRepository).save(cuenta);
    }
    //prueba 7 
    @Test
    @DisplayName("P7: cerrar una cuenta inexistente lanza excepción")
    void cerrarCuentaInexistente() {

     when(cuentaRepository.findById(99L))
          .thenReturn(Optional.empty());
     assertThrows(CuentaNoEncontradaException.class,
        () -> cuentaService.cerrar(99L));
        //anyLog() cualquier valor de tipo long. Junto con never(), nos permite comprobar que el repositorio no intentó eliminar ninguna cuenta
     verify(cuentaRepository, never())
        .deleteById(anyLong());
    }
    //Prueba 8
    @Test
    @DisplayName("P8: cerrar una cuenta sin saldo la elimina")
    void cerrarCuentaSinSaldo() {

        Cuenta cuenta = new Cuenta(
            "1000000000",
            "Rocio Juarez",
            new BigDecimal("0.00")
        );

        cuenta.setId(1L);

        when(cuentaRepository.findById(1L))
            .thenReturn(Optional.of(cuenta));

        cuentaService.cerrar(1L);

        verify(cuentaRepository).deleteById(1L);
    }
    //Prueba 9 
    @Test
    @DisplayName("P9: cerrar una cuenta con saldo lanza excepción")
    void cerrarCuentaConSaldo() {

        Cuenta cuenta = new Cuenta(
            "1000000000",
            "Rocio Juarez",
            new BigDecimal("100.00")
        );

        cuenta.setId(1L);

        when(cuentaRepository.findById(1L))
            .thenReturn(Optional.of(cuenta));

        assertThrows(CuentaConSaldoException.class,
            () -> cuentaService.cerrar(1L));

        verify(cuentaRepository, never())
            .deleteById(anyLong());
    }
    //Prueba 10, cierrer modulo M06
    @Test
    @DisplayName("P10: si el repositorio falla al borrar, propaga la excepción")
    void cerrarCuentaFallaRepositorio() {

        Cuenta cuenta = new Cuenta(
            "1000000000",
            "Rocio Juarez",
            new BigDecimal("0.00")
        );

        cuenta.setId(1L);

        when(cuentaRepository.findById(1L))
            .thenReturn(Optional.of(cuenta));
        //doThrow()	Para simular una excepción, incluso en métodos void.
        doThrow(new IllegalStateException("Error del repositorio"))
            .when(cuentaRepository).deleteById(1L);

        assertThrows(IllegalStateException.class,
            () -> cuentaService.cerrar(1L));
    }
}
