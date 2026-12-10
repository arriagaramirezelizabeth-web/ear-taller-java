package mx.taller.cuentas.api.exception;

public class CuentaBloqueadaException extends ReglaNegocioException {

    public CuentaBloqueadaException(String mensaje) {
        super(mensaje);
    }
}