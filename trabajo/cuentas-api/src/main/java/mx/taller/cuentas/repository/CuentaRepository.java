package mx.taller.cuentas.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import mx.taller.cuentas.model.Cuenta;

public interface CuentaRepository extends JpaRepository<Cuenta, Long> {

    Optional<Cuenta> findByNumero(String numero);

    List<Cuenta> findByTitularContainingIgnoreCase(String texto);
}
