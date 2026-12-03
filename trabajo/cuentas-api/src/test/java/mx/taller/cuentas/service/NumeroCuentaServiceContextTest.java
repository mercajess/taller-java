package mx.taller.cuentas.service;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import mx.taller.cuentas.service.impl.NumeroCuentaServiceImpl;

@SpringBootTest
class NumeroCuentaServiceContextTest {

    private final NumeroCuentaService numeroCuentaService;

    @Autowired
    NumeroCuentaServiceContextTest(NumeroCuentaService numeroCuentaService) {
        this.numeroCuentaService = numeroCuentaService;
    }

    @Test
    void contextLoads_beanExisteYEsImplementacionEsperada() {
        assertNotNull(numeroCuentaService);
        assertInstanceOf(NumeroCuentaServiceImpl.class, numeroCuentaService);
    }

    @Test
    void siguiente_desdeBeanDevuelveDiezDigitos() {
        String numero = numeroCuentaService.siguiente();
        assertTrue(numero.matches("\\d{10}"));
    }
}