package mx.taller.cuentas.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import mx.taller.cuentas.exception.DatoInvalidoException;
import mx.taller.cuentas.exception.MontoInvalidoException;
import mx.taller.cuentas.exception.SaldoInsuficienteException;
import mx.taller.cuentas.util.MontoUtil;

@Entity
@Table(name = "cuentas")
public class Cuenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String numero;

    private String titular;

    @Column(precision = 15, scale = 2)
    private BigDecimal saldo;

    protected Cuenta() {
    }

    public Cuenta(String numero, String titular, BigDecimal saldoInicial) {
        validarTitular(titular);
        if (saldoInicial == null || saldoInicial.compareTo(BigDecimal.ZERO) < 0) {
            throw new MontoInvalidoException("El saldo inicial no puede ser negativo");
        }
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public void actualizarTitular(String nuevoTitular) {
        validarTitular(nuevoTitular);
        this.titular = nuevoTitular;
    }

    private void validarTitular(String titular) {
        if (titular == null || titular.isBlank()) {
            throw new DatoInvalidoException("El titular es obligatorio");
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumero() {
        return numero;
    }

    public String getTitular() {
        return titular;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public void abonar(BigDecimal monto) {
        MontoUtil.validarPositivo(monto);
        this.saldo = this.saldo.add(monto);
    }

    public void cargar(BigDecimal monto) {
        MontoUtil.validarPositivo(monto);
        if (monto.compareTo(this.saldo) > 0) {
            throw new SaldoInsuficienteException("Saldo insuficiente");
        }
        this.saldo = this.saldo.subtract(monto);
    }
}
