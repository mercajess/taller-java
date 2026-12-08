package mx.taller.cuentas.service.impl;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import mx.taller.cuentas.exception.CuentaNoEncontradaException;
import mx.taller.cuentas.exception.CuentaConSaldoException;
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

    @Test
    @DisplayName("P2: consultar cuenta existente devuelve la cuenta encontrada")
    void consultar_cuentaExistente_devuelveCuenta() {
        Cuenta cuenta = new Cuenta("1000000000", "Ana López", new BigDecimal("100.00"));
        cuenta.setId(1L);
        when(cuentaRepository.findById(1L)).thenReturn(Optional.of(cuenta));

        Cuenta encontrada = service.consultar(1L);

        assertSame(cuenta, encontrada);
        verify(cuentaRepository).findById(1L);
    }

    @Test
    @DisplayName("P3: consultar cuenta inexistente lanza CuentaNoEncontradaException")
    void consultar_cuentaInexistente_lanzaCuentaNoEncontradaException() {
        when(cuentaRepository.findById(99L)).thenReturn(Optional.empty());

        CuentaNoEncontradaException ex = assertThrows(
            CuentaNoEncontradaException.class,
            () -> service.consultar(99L)
        );

        assertEquals("No existe la cuenta con id 99", ex.getMessage());
        verify(cuentaRepository).findById(99L);
    }

    @Test
    @DisplayName("P4: listar devuelve todas las cuentas del repositorio")
    void listar_devuelveListaDeCuentas() {
        Cuenta c1 = new Cuenta("1000000000", "Ana López", new BigDecimal("100.00"));
        Cuenta c2 = new Cuenta("1000000001", "Bea Ruiz", new BigDecimal("250.00"));
        when(cuentaRepository.findAll()).thenReturn(List.of(c1, c2));

        List<Cuenta> resultado = service.listar();

        assertEquals(2, resultado.size());
        verify(cuentaRepository).findAll();
    }

    @Test
    @DisplayName("P5 (R5): actualizarTitular de cuenta inexistente lanza CuentaNoEncontradaException y no guarda")
    void actualizarTitular_cuentaInexistente_lanzaCuentaNoEncontradaExceptionYNoGuarda() {
        when(cuentaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(
            CuentaNoEncontradaException.class,
            () -> service.actualizarTitular(99L, "Ana María López")
        );

        verify(cuentaRepository, never()).save(any());
    }

    @Test
    @DisplayName("P6: actualizarTitular de cuenta existente actualiza el nombre y guarda")
    void actualizarTitular_cuentaExistente_actualizaYGuarda() {
        Cuenta cuenta = new Cuenta("1000000000", "Ana López", new BigDecimal("100.00"));
        cuenta.setId(1L);
        when(cuentaRepository.findById(1L)).thenReturn(Optional.of(cuenta));
        when(cuentaRepository.save(cuenta)).thenReturn(cuenta);

        Cuenta actualizada = service.actualizarTitular(1L, "Ana María López");

        assertEquals("Ana María López", actualizada.getTitular());
        verify(cuentaRepository).findById(1L);
        verify(cuentaRepository).save(cuenta);
    }

    @Test
    @DisplayName("P7 (R5): cerrar cuenta inexistente lanza CuentaNoEncontradaException y no elimina")
    void cerrar_cuentaInexistente_lanzaCuentaNoEncontradaExceptionYNoElimina() {
        when(cuentaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(
            CuentaNoEncontradaException.class,
            () -> service.cerrar(99L)
        );

        verify(cuentaRepository, never()).deleteById(any());
    }

    @Test
    @DisplayName("P8 (R6): cerrar cuenta con saldo positivo lanza CuentaConSaldoException y no elimina")
    void cerrar_cuentaConSaldoPositivo_lanzaCuentaConSaldoExceptionYNoElimina() {
        Cuenta cuenta = new Cuenta("1000000000", "Ana López", new BigDecimal("100.00"));
        cuenta.setId(1L);
        when(cuentaRepository.findById(1L)).thenReturn(Optional.of(cuenta));

        assertThrows(
            CuentaConSaldoException.class,
            () -> service.cerrar(1L)
        );

        verify(cuentaRepository, never()).deleteById(any());
    }

    @Test
    @DisplayName("P9: cerrar cuenta existente con saldo cero la elimina del repositorio")
    void cerrar_cuentaConSaldoCero_eliminaCuenta() {
        Cuenta cuenta = new Cuenta("1000000000", "Ana López", BigDecimal.ZERO);
        cuenta.setId(1L);
        when(cuentaRepository.findById(1L)).thenReturn(Optional.of(cuenta));

        service.cerrar(1L);

        verify(cuentaRepository).deleteById(1L);
    }

    @Test
    @DisplayName("P10: cerrar propaga la excepción si el repositorio falla al eliminar")
    void cerrar_fallaAlEliminar_propagaExcepcion() {
        Cuenta cuenta = new Cuenta("1000000000", "Ana López", BigDecimal.ZERO);
        cuenta.setId(1L);
        when(cuentaRepository.findById(1L)).thenReturn(Optional.of(cuenta));
        doThrow(new RuntimeException("Error de base de datos")).when(cuentaRepository).deleteById(1L);

        RuntimeException ex = assertThrows(
            RuntimeException.class,
            () -> service.cerrar(1L)
        );

        assertEquals("Error de base de datos", ex.getMessage());
    }
}
