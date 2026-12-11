package mx.taller.cuentas.api.exception;

// Excepcion para devolver un error 404
public class SucursalNoEncontradaException
        extends RecursoNoEncontradoException {

    public SucursalNoEncontradaException(Long id) {
        super("No existe la sucursal con id " + id);
    }
}