package mx.taller.cuentas.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import mx.taller.cuentas.exception.DatoInvalidoException;
import mx.taller.cuentas.exception.TarjetaNoEncontradaException;
import mx.taller.cuentas.model.Tarjeta;
import mx.taller.cuentas.repository.TarjetaRepository;

@ExtendWith(MockitoExtension.class)
class TarjetaServiceImplTest {

    @Mock
    private TarjetaRepository tarjetaRepository;

    @InjectMocks
    private TarjetaServiceImpl tarjetaService;

    @Test
    void crearTarjetaConDatosValidosGuardaYDevuelve() {
        when(tarjetaRepository.save(any(Tarjeta.class))).thenAnswer(inv -> {
            Tarjeta t = inv.getArgument(0);
            t.setId(1L);
            return t;
        });

        Tarjeta creada = tarjetaService.crear("4000123412341234", "CREDITO", new BigDecimal("15000.00"));

        assertNotNull(creada);
        assertEquals(1L, creada.getId());
        assertEquals("4000123412341234", creada.getNumero());
        assertEquals("CREDITO", creada.getTipo());
        assertEquals(0, new BigDecimal("15000.00").compareTo(creada.getLimite()));
        verify(tarjetaRepository).save(any(Tarjeta.class));
    }

    @Test
    void crearTarjetaConLimiteCeroLanzaDatoInvalido() {
        assertThrows(DatoInvalidoException.class,
                () -> tarjetaService.crear("4000123412341234", "DEBITO", BigDecimal.ZERO));

        verify(tarjetaRepository, never()).save(any(Tarjeta.class));
    }

    @Test
    void buscarPorIdExistenteDevuelveTarjeta() {
        Tarjeta tarjeta = new Tarjeta("4000123412341234", "CREDITO", new BigDecimal("10000.00"));
        tarjeta.setId(1L);
        when(tarjetaRepository.findById(1L)).thenReturn(Optional.of(tarjeta));

        Tarjeta encontrada = tarjetaService.buscarPorId(1L);

        assertSame(tarjeta, encontrada);
    }

    @Test
    void buscarPorIdInexistenteLanzaTarjetaNoEncontrada() {
        when(tarjetaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(TarjetaNoEncontradaException.class, () -> tarjetaService.buscarPorId(99L));
    }
}
