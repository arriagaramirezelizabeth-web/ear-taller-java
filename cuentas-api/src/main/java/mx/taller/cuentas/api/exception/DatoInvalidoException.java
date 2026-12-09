package mx.taller.cuentas.api.exception;

public class DatoInvalidoException extends ReglaNegocioException {
    //crea un contructor que recibe un mensaje y lo pasa al constructor de la clase padre RuntimeException
    public DatoInvalidoException(String mensaje) {
        super(mensaje);
    }
    
}
