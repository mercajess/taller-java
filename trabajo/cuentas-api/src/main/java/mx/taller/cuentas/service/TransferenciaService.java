package mx.taller.cuentas.service;

import java.math.BigDecimal;
import mx.taller.cuentas.model.Cuenta;

public class TransferenciaService {

    public void transferir(Cuenta origen, Cuenta destino, BigDecimal monto) {
        origen.cargar(monto);
        destino.abonar(monto);
    }
}