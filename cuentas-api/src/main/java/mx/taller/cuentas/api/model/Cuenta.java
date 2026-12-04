package mx.taller.cuentas.api.model;

import java.math.BigDecimal;

import lombok.Getter;
import mx.taller.cuentas.api.exception.SaldoInsuficienteException;

//si se pone el setter o getter a nivel cuenta genera de todo, pero si solo quiero uno se los puedo poner. anivel atributo
@Getter 
public class Cuenta {
    private Long id;
    private String numero;
    private String nombre;
    private BigDecimal saldo;

    public Cuenta(String numero, String nombre, BigDecimal saldo) {
        this.numero = numero;
        this.nombre = nombre;
        this.saldo = saldo;
    }

    public void cargar(BigDecimal monto) {
        if(saldo.compareTo(monto)<0){
            throw new SaldoInsuficienteException("Saldo insuficiente ");
        }
        saldo = saldo.subtract(monto);  
    }

}