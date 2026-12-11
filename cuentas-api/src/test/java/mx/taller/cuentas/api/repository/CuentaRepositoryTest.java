package mx.taller.cuentas.api.repository;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import static org.junit.jupiter.api.Assertions.*;

import mx.taller.cuentas.api.model.Cuenta;
import mx.taller.cuentas.api.enums.EstatusCuenta;

@DataJpaTest
class CuentaRepositoryTest {

    private final CuentaRepository repository;
    private final TestEntityManager entityManager;

    @Autowired
    public CuentaRepositoryTest(
            CuentaRepository repository,
            TestEntityManager entityManager) {

        this.repository = repository;
        this.entityManager = entityManager;
    }

    // Prueba 1: guardar
    @Test
    @DisplayName("Guardar una cuenta genera su ID")
    void guardarCuenta() {

        Cuenta cuenta = new Cuenta(
            "1000000000",
            "Rocio Juarez",
            new BigDecimal("100.00"));

        Cuenta guardada = repository.save(cuenta);

        assertNotNull(guardada.getId());
    }

    // Prueba 2: buscar por ID
    @Test
    @DisplayName("Buscar por ID recupera los datos de la cuenta")
    void buscarPorId() {

        Cuenta cuenta = repository.save(new Cuenta(
            "1000000000",
            "Rocio Juarez",
            new BigDecimal("100.00")));

        Long id = cuenta.getId();

        entityManager.flush();
        entityManager.clear();

        Cuenta encontrada = repository.findById(id)
            .orElseThrow();

        assertAll(
            () -> assertEquals("1000000000",
                encontrada.getNumero()),
            () -> assertEquals("Rocio Juarez",
                encontrada.getNombre()),
            () -> assertEquals(new BigDecimal("100.00"),
                encontrada.getSaldo()),
            () -> assertEquals(EstatusCuenta.ACTIVA,
                encontrada.getEstatus())
        );
    }

    // Prueba 3: buscar por número
    @Test
    @DisplayName("Buscar por número encuentra una cuenta existente")
    void buscarPorNumero() {

        repository.save(new Cuenta(
            "1000000000",
            "Rocio Juarez",
            new BigDecimal("100.00")));

        entityManager.flush();
        entityManager.clear();

        assertTrue(repository.findByNumero(
            "1000000000").isPresent());

        assertTrue(repository.findByNumero(
            "9999999999").isEmpty());
    }

    // Prueba 4: eliminar
    @Test
    @DisplayName("Eliminar una cuenta la borra de la base")
    void eliminarCuenta() {

        Cuenta cuenta = repository.save(new Cuenta(
            "1000000000",
            "Rocio Juarez",
            BigDecimal.ZERO));

        Long id = cuenta.getId();

        repository.deleteById(id);

        entityManager.flush();
        entityManager.clear();

        assertTrue(repository.findById(id).isEmpty());
    }
}