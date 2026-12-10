package mx.taller.cuentas.api.model;

import java.math.BigDecimal;

import lombok.Getter;
import mx.taller.cuentas.api.exception.SaldoInsuficienteException;
import mx.taller.cuentas.api.exception.DatoInvalidoException;
import mx.taller.cuentas.api.exception.MontoInvalidoException;
import mx.taller.cuentas.api.util.MontoUtil;
import mx.taller.cuentas.api.enums.EstatusCuenta;
import mx.taller.cuentas.api.exception.CuentaBloqueadaException;

//si se pone el setter o getter a nivel cuenta genera de todo, pero si solo quiero uno se los puedo poner. anivel atributo
@Getter 
public class Cuenta {
    private Long id;
    private String numero;
    private String nombre;
    private BigDecimal saldo;
    private EstatusCuenta estatus;
    
    //Nuevo contructor, ya mejorado para el punto 2 
   //public Cuenta(String numero, String nombre, BigDecimal saldo) {
    public Cuenta(String numero, String nombre, BigDecimal saldoInicial){
        /* 
        // Ciclo 2: validar nombre
        if (nombre == null || nombre.isBlank()) {
            throw new DatoInvalidoException(
                "El nombre es obligatorio"
            );
        }
            */
        //Ciclo 15: validar nombre
        validarTitular(nombre);
        //Ciclo 3
        if ( saldoInicial.compareTo(BigDecimal.ZERO)<0 ) {
            throw new MontoInvalidoException(
                "No puedes tener saldo negativo"
            );
        }
        this.numero = numero;
        this.nombre = nombre;
       this.saldo = saldoInicial;

        // Ciclo 9: toda cuenta nueva nace activa
        this.estatus = EstatusCuenta.ACTIVA;
    }
    /*
    // Ciclo 8
    public void cargar(BigDecimal monto) {
        //Cliclo 7:
        if (monto == null || monto.compareTo(BigDecimal.ZERO) <= 0) {
         throw new MontoInvalidoException("El monto debe ser mayor que cero");
        }
        //ciclo 8 
        if(saldo.compareTo(monto)<0){
            throw new SaldoInsuficienteException("Saldo insuficiente ");
        }
        //parte del ciclo 6, substract quita el monto 
        saldo = saldo.subtract(monto);  
    
    }
    */
    //Modificación para refactor antes de paso 8
    public void cargar(BigDecimal monto) {

         // Ciclo 13: validar cuenta bloqueada
         if (estatus == EstatusCuenta.BLOQUEADA) {
           throw new CuentaBloqueadaException(
               "La cuenta está bloqueada");
        }   

        MontoUtil.validarPositivo(monto);

        if (saldo.compareTo(monto) < 0) {
            throw new SaldoInsuficienteException("Saldo insuficiente ");
        }

     saldo = saldo.subtract(monto);
    }

    //Cliclo 4: abonar 
    /* public void abonar(BigDecimal monto) {
        // Adicion Ciclo 5 
        if (monto == null || monto.compareTo(BigDecimal.ZERO) <= 0) {
        throw new MontoInvalidoException(
            "El monto debe ser mayor que cero");
        }
        saldo = saldo.add(monto);
    }
    //
    */
    public void abonar(BigDecimal monto) {

        // Ciclo 12: validar estatus
        if (estatus == EstatusCuenta.BLOQUEADA) {
            throw new CuentaBloqueadaException(
                "La cuenta está bloqueada");
        }

        MontoUtil.validarPositivo(monto);
        saldo = saldo.add(monto);
    }

    //Ciclo 10: bloquear cuenta    
    public void bloquear() {
         this.estatus = EstatusCuenta.BLOQUEADA;
    }
    //Ciclo 11
    public void desbloquear() {
          this.estatus = EstatusCuenta.ACTIVA;
    }
    public void setId(Long id) {
    this.id = id;
    }
    //Ciclo 14
    public void actualizarTitular(String titular) {
        validarTitular(titular); //ciclo 15
        this.nombre = titular;
    }
    //Ciclo 15
    private void validarTitular(String titular) {
    if (titular == null || titular.isBlank()) {
            throw new DatoInvalidoException(
                "El nombre es obligatorio");
        }
    }
}