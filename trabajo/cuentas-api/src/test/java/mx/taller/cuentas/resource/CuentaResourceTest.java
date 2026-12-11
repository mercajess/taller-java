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
import mx.taller.cuentas.dto.CuentaRequestDto;
import mx.taller.cuentas.exception.CuentaNoEncontradaException;
import mx.taller.cuentas.model.Cuenta;
import mx.taller.cuentas.service.CuentaService;

@ExtendWith(MockitoExtension.class)
class CuentaResourceTest {

    @Mock
    private CuentaService cuentaService;

    @InjectMocks
    private CuentaResource cuentaResource;

    @Test
    void consultarDevuelve200YCuentaExistente() {
        Cuenta cuenta = new Cuenta("1000000001", "Ana López", new BigDecimal("500.00"));
        cuenta.setId(1L);
        when(cuentaService.consultar(1L)).thenReturn(cuenta);

        Response response = cuentaResource.consultar(1L);

        assertEquals(200, response.getStatus());
        assertSame(cuenta, response.getEntity());
    }

    @Test
    void consultarLanzaExcepcionCuandoNoExiste() {
        when(cuentaService.consultar(99L)).thenThrow(new CuentaNoEncontradaException(99L));

        assertThrows(CuentaNoEncontradaException.class, () -> cuentaResource.consultar(99L));
    }

    @Test
    void abrirDevuelve201ConLocationYCuenta() {
        CuentaRequestDto dto = new CuentaRequestDto();
        dto.setTitular("Ana López");
        dto.setSaldoInicial(new BigDecimal("100.00"));

        Cuenta creada = new Cuenta("1000000001", "Ana López", new BigDecimal("100.00"));
        creada.setId(1L);
        when(cuentaService.abrir("Ana López", new BigDecimal("100.00"))).thenReturn(creada);

        Response response = cuentaResource.abrir(dto);

        assertEquals(201, response.getStatus());
        assertEquals(URI.create("/cuentas/1"), response.getLocation());
        assertSame(creada, response.getEntity());
    }

    @Test
    void cerrarDevuelve204YDelegaAlServicio() {
        Response response = cuentaResource.cerrar(1L);

        assertEquals(204, response.getStatus());
        verify(cuentaService).cerrar(1L);
    }
}
