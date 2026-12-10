package mx.taller.cuentas.api.model;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import mx.taller.cuentas.api.exception.DatoInvalidoException;
import mx.taller.cuentas.api.exception.SaldoInsuficienteException;
import mx.taller.cuentas.api.exception.MontoInvalidoException;
import mx.taller.cuentas.api.enums.EstatusCuenta;
import mx.taller.cuentas.api.exception.CuentaBloqueadaException;

public class CuentaTest {
private Cuenta cuenta;

@BeforeEach
public void preparar(){
    cuenta= new Cuenta ("1000000000", "Rocio Juarez", new BigDecimal ("100.00") );
}
//Creo mi primera prueba
@Test 
    @DisplayName("Ciclo 1: guarda el numero y nace sin id")
    public void crearCreada(){
        assertEquals("1000000000", cuenta.getNumero());
        assertNull(cuenta.getId());

    }
/* 
    @Test 
    @DisplayName("Ciclo 8: Saldo insuficiente")
    void cargarMasQueElSaldoInsuficiente () {
        assertThrows(SaldoInsuficienteException.class, 
            ()-> cuenta.cargar(new BigDecimal("100.01")));
        assertEquals(0, cuenta.getSaldo().compareTo(new BigDecimal("100.00")));

    }
    */
//2da prueba
@Test
    @DisplayName("Ciclo 2: no permite crear una cuenta con titular vacío o nulo")
    void crearCuentaConTitularInvalido() {
        assertAll(
            () -> assertThrows(
                DatoInvalidoException.class,
                () -> new Cuenta(
                    "1000000000",
                     " ",
                    new BigDecimal("100.00")
                )
            ),
            () -> assertThrows(
                DatoInvalidoException.class,
                () -> new Cuenta(
                    "1000000000",
                    null,
                    new BigDecimal("100.00")
                )
            )
        );
    }
//prueba 3 
@Test 
    @DisplayName("Ciclo 3: no permite crear una cuenta con saldo negativo")
    void saldoinicialNegativo() {
        assertThrows(MontoInvalidoException.class,()-> new Cuenta (
            "1805",
            "Ana Maria",
            new BigDecimal("-1"))
        );
    }

    //prueba 4
    @Test
    @DisplayName("Ciclo 4: abonar incrementa el saldo de la cuenta")
        void abonarIncrementaSaldo() {

            // Ejecutar la operación
            cuenta.abonar(new BigDecimal("50.00"));

            // Comprobar el resultado
            assertEquals(
            0,
            cuenta.getSaldo().compareTo(
               new BigDecimal("150.00")
            )
        );
    }

    //Prueba 5: Monto invalido 
    @Test
    @DisplayName("Ciclo 5: abonar cero o negativo lanza excepción")
    void abonarMontoInvalido() {
        //assertThrows: verifica que se lance la excepción esperada con Zero y -50
        assertThrows(MontoInvalidoException.class,
            () -> cuenta.abonar(BigDecimal.ZERO));
        assertThrows(MontoInvalidoException.class,
            () -> cuenta.abonar(new BigDecimal("-50.00")));
        //assertEquals verifica que no haya cambaido el saldo y compareTo: comprueba que el saldo siga siendo $100.
        assertEquals(0,
            cuenta.getSaldo().compareTo(new BigDecimal("100.00")));
    }

    //Prueba 6: Cargar monto 
    @Test
    @DisplayName("Ciclo 6: cargar disminuye el saldo de la cuenta")
    void cargarDisminuyeSaldo() {
        //llamo al metodo cargar y le paso monto 30 
        cuenta.cargar(new BigDecimal("30.00"));

        assertEquals(0,
            cuenta.getSaldo().compareTo(new BigDecimal("70.00")));
    }

    //Prueba 7: Cargar monto invalido
    @Test
    @DisplayName("Ciclo 7: cargar cero o negativo lanza excepción")
    void cargarMontoInvalido() {

        assertThrows(MontoInvalidoException.class,
            () -> cuenta.cargar(BigDecimal.ZERO));

        assertThrows(MontoInvalidoException.class,
            () -> cuenta.cargar(new BigDecimal("-30.00")));

        assertEquals(0,
            cuenta.getSaldo().compareTo(new BigDecimal("100.00")));
    }
    @Test
    @DisplayName("Ciclo 8: cargar más del saldo lanza excepción")
    void cargarSaldoInsuficiente() {

        assertThrows(SaldoInsuficienteException.class,
            () -> cuenta.cargar(new BigDecimal("100.01")));

        assertEquals(0,
            cuenta.getSaldo().compareTo(new BigDecimal("100.00")));
    }
    
    //Ciclo 9 
    @Test
    @DisplayName("Ciclo 9: una cuenta nueva nace activa")
    void cuentaNuevaActiva() {

        assertEquals(EstatusCuenta.ACTIVA, cuenta.getEstatus());
    }
    
    //Ciclo 10
    @Test
    @DisplayName("Ciclo 10: bloquear cambia el estatus de la cuenta")
    void bloquearCuenta() {

        cuenta.bloquear();

        assertEquals(EstatusCuenta.BLOQUEADA, cuenta.getEstatus());
    }
    //ciclo 11 
    @Test
    @DisplayName("Ciclo 11: desbloquear devuelve la cuenta a activa")
    void desbloquearCuenta() {
        //Nace activa, por eso  bloqueo primero 
        cuenta.bloquear();

        cuenta.desbloquear();

        assertEquals(EstatusCuenta.ACTIVA, cuenta.getEstatus());
    }

    //Ciclo 12
    @Test
    @DisplayName("Ciclo 12: una cuenta bloqueada no acepta abonos")
    void cuentaBloqueadaNoAceptaAbonos() {

        cuenta.bloquear();

        assertThrows(CuentaBloqueadaException.class,
            () -> cuenta.abonar(new BigDecimal("50.00")));

        assertEquals(0,
            cuenta.getSaldo().compareTo(new BigDecimal("100.00")));
    }   

    //Ciclo 13
    @Test
    @DisplayName("Ciclo 13: una cuenta bloqueada no acepta cargos")
    void cuentaBloqueadaNoAceptaCargos() {

     cuenta.bloquear();

        assertThrows(CuentaBloqueadaException.class,
          () -> cuenta.cargar(new BigDecimal("30.00")));

        assertEquals(0,
          cuenta.getSaldo().compareTo(new BigDecimal("100.00")));
    }
    //Ciclo 14: Cambio modificado en M06-dia6
    @Test
    @DisplayName("Ciclo 14: actualizar titular cambia el nombre")
    void actualizarTitularCambiaNombre() {
        cuenta.actualizarTitular("Ana María López");
        assertEquals("Ana María López", cuenta.getNombre());
    }
    //Ciclo 15: Cambio modificado en M06-dia6
    @Test
    @DisplayName("Ciclo 15: actualizar titular vacío o nulo lanza excepción")
    void actualizarTitularInvalido() {

        String nombreOriginal = cuenta.getNombre();
        assertThrows(DatoInvalidoException.class,
            () -> cuenta.actualizarTitular("  "));
        assertEquals(nombreOriginal, cuenta.getNombre());
        assertThrows(DatoInvalidoException.class,
            () -> cuenta.actualizarTitular(null));
        assertEquals(nombreOriginal, cuenta.getNombre());
    }
}
