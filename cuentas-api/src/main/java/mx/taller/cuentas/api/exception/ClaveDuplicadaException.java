package mx.taller.cuentas.api.exception;

// Excepcion para devolver un error 409
public class ClaveDuplicadaException
        extends ReglaNegocioException {

    public ClaveDuplicadaException(String mensaje) {
        super(mensaje);
    }
}