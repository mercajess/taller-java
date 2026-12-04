package mx.taller.cuentas.model;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import mx.taller.cuentas.model.Cuenta;

class CuentaTest {

    private Cuenta cuenta;

    @BeforeEach
    void setUp() {
        cuenta = new Cuenta("1000000000", "Ana López", new BigDecimal("100.00"));
    }

    private void assertSaldo(String esperado) {
        assertEquals(0, new BigDecimal(esperado).compareTo(cuenta.getSaldo()));
    }

    @Test
    @DisplayName("Ciclo 1: cuenta nueva guarda número, titular y saldo inicial, y su id es null")
    void cuentaNueva_guardaDatosInicialesYIdEsNull() {
        assertAll(
            () -> assertNull(cuenta.getId()),
            () -> assertEquals("1000000000", cuenta.getNumero()),
            () -> assertEquals("Ana López", cuenta.getTitular()),
            () -> assertSaldo("100.00")
        );
    }
}