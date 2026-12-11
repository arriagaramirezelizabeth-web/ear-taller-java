package mx.taller.cuentas.api.model;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import mx.taller.cuentas.api.exception.SaldoInsuficienteException;
import mx.taller.cuentas.api.exception.DatoInvalidoException;
import mx.taller.cuentas.api.exception.MontoInvalidoException;
import mx.taller.cuentas.api.exception.CuentaBloqueadaException;
import mx.taller.cuentas.api.util.MontoUtil;
import mx.taller.cuentas.api.enums.EstatusCuenta;

// M09: Persistencia
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;

@Getter
@Entity
@Table(name = "cuentas")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Cuenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String numero;

    private String nombre;

    @Column(precision = 15, scale = 2)
    private BigDecimal saldo;

    @Enumerated(EnumType.STRING)
    private EstatusCuenta estatus;

    // Constructor de dominio
    public Cuenta(String numero, String nombre, BigDecimal saldoInicial) {

        // Ciclo 15: validar nombre
        validarTitular(nombre);

        // Ciclo 3: validar saldo inicial
        if (saldoInicial.compareTo(BigDecimal.ZERO) < 0) {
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

    // Ciclos 6, 7, 8 y 13: cargar
    public void cargar(BigDecimal monto) {

        if (estatus == EstatusCuenta.BLOQUEADA) {
            throw new CuentaBloqueadaException(
                "La cuenta está bloqueada");
        }

        MontoUtil.validarPositivo(monto);

        if (saldo.compareTo(monto) < 0) {
            throw new SaldoInsuficienteException(
                "Saldo insuficiente ");
        }

        saldo = saldo.subtract(monto);
    }

    // Ciclos 4, 5 y 12: abonar
    public void abonar(BigDecimal monto) {

        if (estatus == EstatusCuenta.BLOQUEADA) {
            throw new CuentaBloqueadaException(
                "La cuenta está bloqueada");
        }

        MontoUtil.validarPositivo(monto);

        saldo = saldo.add(monto);
    }

    // Ciclo 10: bloquear cuenta
    public void bloquear() {
        this.estatus = EstatusCuenta.BLOQUEADA;
    }

    // Ciclo 11: desbloquear cuenta
    public void desbloquear() {
        this.estatus = EstatusCuenta.ACTIVA;
    }

    // Asignación manual de ID
    public void setId(Long id) {
        this.id = id;
    }

    // Ciclo 14: actualizar titular
    public void actualizarTitular(String titular) {
        validarTitular(titular);
        this.nombre = titular;
    }

    // Ciclo 15: validar titular
    private void validarTitular(String titular) {

        if (titular == null || titular.isBlank()) {
            throw new DatoInvalidoException(
                "El nombre es obligatorio");
        }
    }
}