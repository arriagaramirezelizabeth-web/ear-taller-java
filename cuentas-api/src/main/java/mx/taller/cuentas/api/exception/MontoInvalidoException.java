package mx.taller.cuentas.api.exception;

//public class MontoInvalidoException extends RuntimeException {
public class MontoInvalidoException extends DatoInvalidoException {
    public MontoInvalidoException (String mensaje){
        super (mensaje);
    }   
}