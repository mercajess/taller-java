package mx.taller.cuentas.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import mx.taller.cuentas.model.Cuenta;

@DataJpaTest
class CuentaRepositoryTest {

    private final CuentaRepository repo;
    private final TestEntityManager em;

    @Autowired
    CuentaRepositoryTest(CuentaRepository repo, TestEntityManager em) {
        this.repo = repo;
        this.em = em;
    }

    @Test
    void guardarAsignaId() {
        Cuenta guardada = repo.save(new Cuenta("1000000001", "Ana López", new BigDecimal("100.00")));
        assertNotNull(guardada.getId());
    }

    @Test
    void buscarPorIdLeeDeLaBase() {
        Cuenta guardada = repo.save(new Cuenta("1000000002", "Bea Ruiz", new BigDecimal("250.50")));
        em.flush();
        em.clear();

        Optional<Cuenta> encontrada = repo.findById(guardada.getId());
        assertTrue(encontrada.isPresent());
        assertEquals("Bea Ruiz", encontrada.get().getTitular());
        assertEquals(0, new BigDecimal("250.50").compareTo(encontrada.get().getSaldo()));
    }

    @Test
    void buscarPorNumeroEncuentraCuenta() {
        repo.save(new Cuenta("1000000003", "Carlos Díaz", new BigDecimal("500.00")));
        em.flush();
        em.clear();

        Optional<Cuenta> encontrada = repo.findByNumero("1000000003");
        assertTrue(encontrada.isPresent());
        assertEquals("Carlos Díaz", encontrada.get().getTitular());
    }

    @Test
    void eliminarBorraDeLaBase() {
        Cuenta guardada = repo.save(new Cuenta("1000000004", "Diana Mora", new BigDecimal("0.00")));
        em.flush();
        em.clear();

        repo.deleteById(guardada.getId());
        em.flush();
        em.clear();

        assertTrue(repo.findById(guardada.getId()).isEmpty());
    }
}
