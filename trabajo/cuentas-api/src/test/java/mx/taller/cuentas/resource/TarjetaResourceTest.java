package mx.taller.cuentas.resource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.net.URI;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import jakarta.ws.rs.core.Response;
import mx.taller.cuentas.dto.TarjetaRequestDto;
import mx.taller.cuentas.exception.TarjetaNoEncontradaException;
import mx.taller.cuentas.model.Tarjeta;
import mx.taller.cuentas.service.TarjetaService;

@ExtendWith(MockitoExtension.class)
class TarjetaResourceTest {

    @Mock
    private TarjetaService tarjetaService;

    @InjectMocks
    private TarjetaResource tarjetaResource;

    @Test
    void buscarPorIdDevuelve200YTarjetaExistente() {
        Tarjeta tarjeta = new Tarjeta("4000123412341234", "CREDITO", new BigDecimal("15000.00"));
        tarjeta.setId(1L);
        when(tarjetaService.buscarPorId(1L)).thenReturn(tarjeta);

        Response response = tarjetaResource.buscarPorId(1L);

        assertEquals(200, response.getStatus());
        assertSame(tarjeta, response.getEntity());
    }

    @Test
    void buscarPorIdLanzaExcepcionCuandoNoExiste() {
        when(tarjetaService.buscarPorId(99L)).thenThrow(new TarjetaNoEncontradaException(99L));

        assertThrows(TarjetaNoEncontradaException.class, () -> tarjetaResource.buscarPorId(99L));
    }

    @Test
    void crearDevuelve201ConLocationYTarjeta() {
        TarjetaRequestDto dto = new TarjetaRequestDto();
        dto.setNumero("4000123412341234");
        dto.setTipo("CREDITO");
        dto.setLimite(new BigDecimal("15000.00"));

        Tarjeta creada = new Tarjeta("4000123412341234", "CREDITO", new BigDecimal("15000.00"));
        creada.setId(1L);
        when(tarjetaService.crear("4000123412341234", "CREDITO", new BigDecimal("15000.00")))
                .thenReturn(creada);

        Response response = tarjetaResource.crear(dto);

        assertEquals(201, response.getStatus());
        assertEquals(URI.create("/tarjetas/1"), response.getLocation());
        assertSame(creada, response.getEntity());
    }

    @Test
    void eliminarDevuelve204YDelegaAlServicio() {
        Response response = tarjetaResource.eliminar(1L);

        assertEquals(204, response.getStatus());
        verify(tarjetaService).eliminar(1L);
    }
}
