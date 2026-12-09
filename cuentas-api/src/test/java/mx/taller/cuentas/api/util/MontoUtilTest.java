package mx.taller.cuentas.api.util;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

import mx.taller.cuentas.api.exception.DatoInvalidoException;
import mx.taller.cuentas.api.exception.MontoInvalidoException;

class MontoUtilTest {

    @Test
    @DisplayName("Un monto positivo es válido")
    void montoPositivoValido() {
        //comprueba que no se lance ninguna excepción.
        assertDoesNotThrow(
            () -> MontoUtil.validarPositivo(
                new BigDecimal("50.00")));
    }

    @Test
    @DisplayName("Cero, negativo y nulo son montos inválidos")
    void montoInvalido() {
        assertThrows(MontoInvalidoException.class,
            () -> MontoUtil.validarPositivo(BigDecimal.ZERO));

        assertThrows(MontoInvalidoException.class,
            () -> MontoUtil.validarPositivo(
                new BigDecimal("-50.00")));

        assertThrows(MontoInvalidoException.class,
            () -> MontoUtil.validarPositivo(null));
    }

    @Test
    @DisplayName("MontoInvalidoException es un DatoInvalidoException")
    void jerarquiaExcepciones() {
        //comprueba que un objeto pertenece a una determinada clase o hereda de ella.
        assertInstanceOf(DatoInvalidoException.class,
            new MontoInvalidoException("Monto inválido"));
    }
}