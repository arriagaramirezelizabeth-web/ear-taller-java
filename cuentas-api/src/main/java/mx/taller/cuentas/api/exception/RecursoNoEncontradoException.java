package mx.taller.cuentas.api.exception;

public class RecursoNoEncontradoException
        extends ReglaNegocioException {

    public RecursoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}