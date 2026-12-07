package mx.taller.cuentas.service.impl;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import mx.taller.cuentas.model.Cuenta;
import mx.taller.cuentas.repository.CuentaRepository;
import mx.taller.cuentas.service.NumeroCuentaService;

@ExtendWith(MockitoExtension.class)
class CuentaServiceImplTest {

    @Mock
    private CuentaRepository cuentaRepository;

    @Mock
    private NumeroCuentaService numeroCuentaService;

    @InjectMocks
    private CuentaServiceImpl service;

    @Test
    @DisplayName("P1: abrir genera número, guarda la cuenta y la devuelve con id asignado")
    void abrir_datosValidos_generaNumeroYGuardaCuenta() {
        when(numeroCuentaService.siguiente()).thenReturn("1000000000");
        when(cuentaRepository.save(any(Cuenta.class))).thenAnswer(invocacion -> {
            Cuenta cuenta = invocacion.getArgument(0);
            cuenta.setId(1L);
            return cuenta;
        });

        Cuenta creada = service.abrir("Ana López", new BigDecimal("100.00"));

        assertAll(
            () -> assertNotNull(creada),
            () -> assertEquals(1L, creada.getId()),
            () -> assertEquals("1000000000", creada.getNumero()),
            () -> assertEquals("Ana López", creada.getTitular()),
            () -> assertEquals(0, new BigDecimal("100.00").compareTo(creada.getSaldo()))
        );
        verify(numeroCuentaService).siguiente();
        verify(cuentaRepository).save(any(Cuenta.class));
    }
}
