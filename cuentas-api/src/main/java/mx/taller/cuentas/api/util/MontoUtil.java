package mx.taller.cuentas.api.util;

import java.math.BigDecimal;
import mx.taller.cuentas.api.exception.MontoInvalidoException;

//Public: Evita que otras clases hereden de MontoUtil
public final class MontoUtil {
    //Pricate: Evita que se creen objetos de MontoUtil
    private MontoUtil() {
    }
    //static	Permite llamar al método sin crear un objeto
    //void	No devuelve ningún valor; solamente valida
    public static void validarPositivo(BigDecimal monto) {
     if (monto == null || monto.compareTo(BigDecimal.ZERO) <= 0) {
            throw new MontoInvalidoException(
                "El monto debe ser mayor que cero");
        }
    }
}