package mx.taller.cuentas.service.impl;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import mx.taller.cuentas.exception.ReglaNegocioException;
import mx.taller.cuentas.exception.TarjetaNoEncontradaException;
import mx.taller.cuentas.model.Tarjeta;
import mx.taller.cuentas.repository.TarjetaRepository;
import mx.taller.cuentas.service.TarjetaService;

@Service
public class TarjetaServiceImpl implements TarjetaService {

    private final TarjetaRepository tarjetaRepository;

    public TarjetaServiceImpl(TarjetaRepository tarjetaRepository) {
        this.tarjetaRepository = tarjetaRepository;
    }

    @Override
    public Tarjeta crear(String numero, String tipo, BigDecimal limite) {
        Tarjeta tarjeta = new Tarjeta(numero, tipo, limite);
        if (tarjetaRepository.findByNumero(numero).isPresent()) {
            throw new ReglaNegocioException("Ya existe una tarjeta con el número " + numero);
        }
        return tarjetaRepository.save(tarjeta);
    }

    @Override
    public Tarjeta buscarPorId(Long id) {
        return tarjetaRepository.findById(id)
                .orElseThrow(() -> new TarjetaNoEncontradaException(id));
    }

    @Override
    public List<Tarjeta> listar() {
        return tarjetaRepository.findAll();
    }

    @Override
    public Tarjeta actualizar(Long id, String tipo, BigDecimal limite) {
        Tarjeta tarjeta = buscarPorId(id);
        tarjeta.actualizar(tipo, limite);
        return tarjetaRepository.save(tarjeta);
    }

    @Override
    public void eliminar(Long id) {
        Tarjeta tarjeta = buscarPorId(id);
        tarjetaRepository.delete(tarjeta);
    }
}
