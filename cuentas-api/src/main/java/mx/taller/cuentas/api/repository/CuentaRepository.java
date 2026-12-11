package mx.taller.cuentas.api.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import mx.taller.cuentas.api.model.Cuenta;

public interface CuentaRepository
        extends JpaRepository<Cuenta, Long> {

    Optional<Cuenta> findByNumero(String numero);

    List<Cuenta> findByNombreContainingIgnoreCase(String nombre);
}