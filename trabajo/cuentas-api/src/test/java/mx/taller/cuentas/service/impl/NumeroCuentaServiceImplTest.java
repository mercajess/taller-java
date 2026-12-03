package mx.taller.cuentas.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import mx.taller.cuentas.service.NumeroCuentaService;

class NumeroCuentaServiceImplTest {

    private NumeroCuentaService servicio;

    @BeforeEach
    void setUp() {
        servicio = new NumeroCuentaServiceImpl();
    }

    @Test
    void siguiente_devuelveDiezDigitos() {
        String numero = servicio.siguiente();
        assertTrue(numero.matches("\\d{10}"));
    }

    @Test
    void siguiente_devuelveNumerosDistintosYConsecutivos() {
        long primero = Long.parseLong(servicio.siguiente());
        long segundo = Long.parseLong(servicio.siguiente());

        assertNotEquals(primero, segundo);
        assertEquals(primero + 1, segundo);
    }
}