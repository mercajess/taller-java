package mx.taller.cuentas.service;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import mx.taller.cuentas.exception.DatoInvalidoException;
import mx.taller.cuentas.model.Cuenta;
import mx.taller.cuentas.exception.SaldoInsuficienteException;

class TransferenciaServiceTest {

    private TransferenciaService service;
    private Cuenta origen;
    private Cuenta destino;

    @BeforeEach
    void setUp() {
        service = new TransferenciaService();
        origen = new Cuenta("1000000001", "Ana López", new BigDecimal("200.00"));
        destino = new Cuenta("1000000002", "Luis Pérez", new BigDecimal("50.00"));
    }

    private void assertSaldos(String esperadoOrigen, String esperadoDestino) {
        assertAll(
            () -> assertEquals(0, new BigDecimal(esperadoOrigen).compareTo(origen.getSaldo())),
            () -> assertEquals(0, new BigDecimal(esperadoDestino).compareTo(destino.getSaldo()))
        );
    }

    @Test
    @DisplayName("Ciclo 10: transferir un monto válido mueve el dinero de origen a destino")
    void transferir_montoValido_mueveSaldoDeOrigenADestino() {
        service.transferir(origen, destino, new BigDecimal("75.00"));
        assertSaldos("125.00", "125.00");
    }

    @Test
    @DisplayName("Ciclo 11: transferir a la misma cuenta lanza DatoInvalidoException y no cambia el saldo")
    void transferir_mismaCuenta_lanzaDatoInvalidoExceptionYNoCambiaSaldo() {
        assertThrows(DatoInvalidoException.class,
            () -> service.transferir(origen, origen, new BigDecimal("50.00")));
        assertEquals(0, new BigDecimal("200.00").compareTo(origen.getSaldo()));
    }
    @Test
    @DisplayName("Ciclo 12: transferir con saldo insuficiente lanza SaldoInsuficienteException y no altera ninguna cuenta")
    void transferir_saldoInsuficiente_lanzaSaldoInsuficienteExceptionYNoAlteraSaldos() {
        assertThrows(SaldoInsuficienteException.class,
            () -> service.transferir(origen, destino, new BigDecimal("200.01")));
        assertSaldos("200.00", "50.00");
    }
}