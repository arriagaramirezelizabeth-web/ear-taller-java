package mx.taller.cuentas.api.exception;

/**
 * SaldoInsuficienteException
 */
//para el ciclo 8 cambie el extends RuntimeException por ReglaNegocioException
public class SaldoInsuficienteException extends ReglaNegocioException  {
    public SaldoInsuficienteException(String mensaje)
 {
    //hereda los métodos de la clase padre RuntimeException
    super(mensaje);
 }
}