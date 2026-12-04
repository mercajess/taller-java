package mx.taller.cuentas.service;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import mx.taller.cuentas.model.Cuenta;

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
}