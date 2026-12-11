package mx.taller.cuentas.api.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import mx.taller.cuentas.api.model.Sucursal;

public interface SucursalRepository
        extends JpaRepository<Sucursal, Long> {

    // Busca una sucursal por su clave y método solicitado en el examen 
    Optional<Sucursal> findByClave(String clave);
}