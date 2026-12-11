package mx.taller.cuentas.resource;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import mx.taller.cuentas.service.CuentaService;

/**
 * Material base del módulo 10: la prueba unitaria del recurso.
 * CuentaResource se prueba como una clase Java más: el servicio es un mock,
 * no hay servidor ni HTTP. Las pruebas las escribes tú (demo y práctica guiada).
 */
@ExtendWith(MockitoExtension.class)
class CuentaResourceTest {

    @Mock
    private CuentaService cuentaService;

    @InjectMocks
    private CuentaResource cuentaResource;

}
