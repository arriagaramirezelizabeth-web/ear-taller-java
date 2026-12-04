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

    @Test 
    @DisplayName("Ciclo 8: Saldo insuficiente")
    void cargarMasQueElSaldoInsuficiente () {
        assertThrows(SaldoInsuficienteException.class, 
            ()-> cuenta.cargar(new BigDecimal("100.01")));
        assertEquals(0, cuenta.getSaldo().compareTo(new BigDecimal("100.00")));

    }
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
    void saldoinicialNegativo() {
        assertThrows(MontoInvalidoException.class,()-> new Cuenta (
            "1805",
            "Ana Maria",
            new BigDecimal("-1"))
        );
    }

}
