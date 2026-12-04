package mx.taller.cuentas.api.exception;

public class MontoInvalidoException extends RuntimeException {
    public MontoInvalidoException (String mensaje){
        super (mensaje);
    }   
}