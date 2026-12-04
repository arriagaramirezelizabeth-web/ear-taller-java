package mx.taller.cuentas.api.exception;

/**
 * SaldoInsuficienteException
 */
public class SaldoInsuficienteException extends RuntimeException {
    public SaldoInsuficienteException(String mensaje)
 {
    //hereda los métodos de la clase padre RuntimeException
    super(mensaje);
 }
}