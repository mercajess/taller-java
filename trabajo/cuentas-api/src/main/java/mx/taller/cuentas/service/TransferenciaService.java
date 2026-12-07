package mx.taller.cuentas.service;

import java.math.BigDecimal;
import mx.taller.cuentas.exception.DatoInvalidoException;
import mx.taller.cuentas.model.Cuenta;

public class TransferenciaService {

    public void transferir(Cuenta origen, Cuenta destino, BigDecimal monto) {
        if (origen == null || destino == null) {
            throw new DatoInvalidoException("Las cuentas origen y destino son obligatorias");
        }
        if (origen == destino || (origen.getNumero() != null && origen.getNumero().equals(destino.getNumero()))) {
            throw new DatoInvalidoException("No se puede transferir a la misma cuenta");
        }
        origen.cargar(monto);
        destino.abonar(monto);
    }
}