package mx.taller.cuentas.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import mx.taller.cuentas.exception.DatoInvalidoException;
import mx.taller.cuentas.util.MontoUtil;

@Entity
@Table(name = "tarjetas")
public class Tarjeta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numero;

    private String tipo;

    @Column(precision = 15, scale = 2)
    private BigDecimal limite;

    protected Tarjeta() {
    }

    public Tarjeta(String numero, String tipo, BigDecimal limite) {
        if (numero == null || numero.isBlank()) {
            throw new DatoInvalidoException("El número de tarjeta es obligatorio");
        }
        if (tipo == null || tipo.isBlank()) {
            throw new DatoInvalidoException("El tipo de tarjeta es obligatorio");
        }
        MontoUtil.validarPositivo(limite);
        this.numero = numero;
        this.tipo = tipo;
        this.limite = limite;
    }

    public void actualizar(String tipo, BigDecimal limite) {
        if (tipo == null || tipo.isBlank()) {
            throw new DatoInvalidoException("El tipo de tarjeta es obligatorio");
        }
        MontoUtil.validarPositivo(limite);
        this.tipo = tipo;
        this.limite = limite;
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

    public String getTipo() {
        return tipo;
    }

    public BigDecimal getLimite() {
        return limite;
    }
}
