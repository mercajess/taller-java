package mx.taller.cuentas.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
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
    @DisplayName("Ciclo 1: crea cuenta con datos válidos")
    void constructor_datosValidos_creaCuenta() {
        assertEquals("1000000000", cuenta.getNumero());
        assertEquals("Ana López", cuenta.getTitular());
        assertSaldo("100.00");
    }

    @Test
    @DisplayName("Ciclo 2a (R1): titular nulo lanza DatoInvalidoException")
    void constructor_titularNulo_lanzaDatoInvalidoException() {
        assertThrows(DatoInvalidoException.class,
            () -> new Cuenta("1000000000", null, new BigDecimal("100.00")));
    }

    @Test
    @DisplayName("Ciclo 2b (R1): titular vacío lanza DatoInvalidoException")
    void constructor_titularVacio_lanzaDatoInvalidoException() {
        assertThrows(DatoInvalidoException.class,
            () -> new Cuenta("1000000000", "   ", new BigDecimal("100.00")));
    }

    @Test
    @DisplayName("Ciclo 3a (R4): saldo inicial nulo lanza MontoInvalidoException")
    void constructor_saldoNulo_lanzaMontoInvalidoException() {
        assertThrows(MontoInvalidoException.class,
            () -> new Cuenta("1000000000", "Ana López", null));
    }

    @Test
    @DisplayName("Ciclo 3b (R4): saldo inicial negativo lanza MontoInvalidoException")
    void constructor_saldoNegativo_lanzaMontoInvalidoException() {
        assertThrows(MontoInvalidoException.class,
            () -> new Cuenta("1000000000", "Ana López", new BigDecimal("-1.00")));
    }

    @Test
    @DisplayName("Ciclo 4: abonar monto positivo suma al saldo")
    void abonar_montoPositivo_sumaAlSaldo() {
        cuenta.abonar(new BigDecimal("50.00"));
        assertSaldo("150.00");
    }

    @Test
    @DisplayName("Ciclo 5a (R2): abonar cero lanza MontoInvalidoException y no cambia el saldo")
    void abonar_montoCero_lanzaMontoInvalidoExceptionYNoCambiaSaldo() {
        assertThrows(MontoInvalidoException.class, () -> cuenta.abonar(BigDecimal.ZERO));
        assertSaldo("100.00");
    }

    @Test
    @DisplayName("Ciclo 5b (R2): abonar negativo lanza MontoInvalidoException y no cambia el saldo")
    void abonar_montoNegativo_lanzaMontoInvalidoExceptionYNoCambiaSaldo() {
        assertThrows(MontoInvalidoException.class, () -> cuenta.abonar(new BigDecimal("-5.00")));
        assertSaldo("100.00");
    }

    @Test
    @DisplayName("Ciclo 6: cargar monto válido resta del saldo")
    void cargar_montoValido_restaDelSaldo() {
        cuenta.cargar(new BigDecimal("40.00"));
        assertSaldo("60.00");
    }

    @Test
    @DisplayName("Ciclo 7a (R2): cargar cero lanza MontoInvalidoException y no cambia el saldo")
    void cargar_montoCero_lanzaMontoInvalidoExceptionYNoCambiaSaldo() {
        assertThrows(MontoInvalidoException.class, () -> cuenta.cargar(BigDecimal.ZERO));
        assertSaldo("100.00");
    }

    @Test
    @DisplayName("Ciclo 7b (R2): cargar negativo lanza MontoInvalidoException y no cambia el saldo")
    void cargar_montoNegativo_lanzaMontoInvalidoExceptionYNoCambiaSaldo() {
        assertThrows(MontoInvalidoException.class, () -> cuenta.cargar(new BigDecimal("-10.00")));
        assertSaldo("100.00");
    }

    @Test
    @DisplayName("Ciclo 8 (R3): cargar más del saldo disponible lanza SaldoInsuficienteException y no cambia el saldo")
    void cargar_montoMayorAlSaldo_lanzaSaldoInsuficienteExceptionYNoCambiaSaldo() {
        assertThrows(SaldoInsuficienteException.class, () -> cuenta.cargar(new BigDecimal("100.01")));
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
        assertThrows(DatoInvalidoException.class, () -> cuenta.actualizarTitular("   "));
        assertThrows(DatoInvalidoException.class, () -> cuenta.actualizarTitular(null));
        assertEquals("Ana López", cuenta.getTitular());
    }
}
