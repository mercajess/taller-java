package mx.taller.cuentas.model;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import mx.taller.cuentas.exception.DatoInvalidoException;
import mx.taller.cuentas.exception.MontoInvalidoException;
import mx.taller.cuentas.exception.SaldoInsuficienteException;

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

    @Test
    @DisplayName("Ciclo 2 (R1): titular vacío o nulo lanza DatoInvalidoException")
    void crearCuenta_conTitularVacioONulo_lanzaDatoInvalidoException() {
        assertAll(
            () -> assertThrows(DatoInvalidoException.class,
                () -> new Cuenta("1000000000", "   ", new BigDecimal("100.00"))),
            () -> assertThrows(DatoInvalidoException.class,
                () -> new Cuenta("1000000000", null, new BigDecimal("100.00")))
        );
    }

    @Test
    @DisplayName("Ciclo 3 (R1): saldo inicial negativo lanza MontoInvalidoException")
    void crearCuenta_conSaldoInicialNegativo_lanzaMontoInvalidoException() {
        assertThrows(MontoInvalidoException.class,
            () -> new Cuenta("1000000000", "Ana López", new BigDecimal("-0.01")));
    }

    @Test
    @DisplayName("Ciclo 4 (R2): abonar un monto positivo incrementa el saldo")
    void abonar_montoPositivo_incrementaSaldo() {
        cuenta.abonar(new BigDecimal("50.00"));
        assertSaldo("150.00");
    }

    @Test
    @DisplayName("Ciclo 5 (R2): abonar cero o negativo lanza MontoInvalidoException y no cambia el saldo")
    void abonar_montoCeroONegativo_lanzaMontoInvalidoExceptionYNoCambiaSaldo() {
        assertAll(
            () -> assertThrows(MontoInvalidoException.class,
                () -> cuenta.abonar(BigDecimal.ZERO)),
            () -> assertThrows(MontoInvalidoException.class,
                () -> cuenta.abonar(new BigDecimal("-10.00")))
        );
        assertSaldo("100.00");
    }
    
    @Test
    @DisplayName("Ciclo 6 (R2): cargar un monto positivo reduce el saldo")
    void cargar_montoPositivo_reduceSaldo() {
        cuenta.cargar(new BigDecimal("30.00"));
        assertSaldo("70.00");
    }
    
    @Test
    @DisplayName("Ciclo 7 (R2): cargar cero o negativo lanza MontoInvalidoException y no cambia el saldo")
    void cargar_montoCeroONegativo_lanzaMontoInvalidoExceptionYNoCambiaSaldo() {
        assertAll(
            () -> assertThrows(MontoInvalidoException.class,
                () -> cuenta.cargar(BigDecimal.ZERO)),
            () -> assertThrows(MontoInvalidoException.class,
                () -> cuenta.cargar(new BigDecimal("-10.00")))
        );
        assertSaldo("100.00");
    }

    @Test
    @DisplayName("Ciclo 8 (R3): cargar más del saldo disponible lanza SaldoInsuficienteException y no cambia el saldo")
    void cargar_montoMayorAlSaldo_lanzaSaldoInsuficienteExceptionYNoCambiaSaldo() {
        assertThrows(SaldoInsuficienteException.class,
            () -> cuenta.cargar(new BigDecimal("100.01")));
        assertSaldo("100.00");
    }

    @Test
    @DisplayName("Ciclo 9 (R3): cargar el saldo exacto deja la cuenta en cero")
    void cargar_montoIgualAlSaldo_dejaSaldoEnCero() {
        cuenta.cargar(new BigDecimal("100.00"));
        assertSaldo("0.00");
    }

    

    @Test
    @DisplayName("Ciclo 14: actualizarTitular cambia el titular")
    void actualizarTitular_nombreValido_cambiaTitular() {
        cuenta.actualizarTitular("Ana María López");
        assertEquals("Ana María López", cuenta.getTitular());
    }

    @Test
    @DisplayName("Ciclo 15 (R1): actualizarTitular vacío o nulo lanza DatoInvalidoException y no cambia el titular")
    void actualizarTitular_vacioONulo_lanzaDatoInvalidoExceptionYNoCambiaTitular() {
        assertAll(
            () -> assertThrows(DatoInvalidoException.class, () -> cuenta.actualizarTitular("   ")),
            () -> assertThrows(DatoInvalidoException.class, () -> cuenta.actualizarTitular(null))
        );
        assertEquals("Ana López", cuenta.getTitular());
    }
}
