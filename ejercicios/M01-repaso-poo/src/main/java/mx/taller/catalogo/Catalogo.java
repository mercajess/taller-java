package mx.taller.catalogo;

import java.math.BigDecimal;
import java.util.List;

/**
 * Catálogo de productos. Se consulta con Streams (kata de la práctica autónoma).
 *
 * <p>Las tres consultas trabajan con el <b>precio final</b> de cada producto
 * ({@link Producto#precioFinal()}), no con el precio base, y respetan el orden
 * en que los productos vienen en la lista.
 */
public class Catalogo {

    private final List<Producto> productos;

    /**
     * @param productos productos del catálogo; no puede ser nula (sí puede estar vacía)
     * @throws IllegalArgumentException si la lista es nula
     */
    public Catalogo(List<Producto> productos) {
        if (productos == null) {
            throw new IllegalArgumentException("La lista de productos es obligatoria");
        }
        this.productos = List.copyOf(productos);
    }

    /**
     * @return los productos del catálogo (lista de solo lectura)
     */
    public List<Producto> getProductos() {
        return productos;
    }

    public BigDecimal totalInventario() {
        return productos.stream()
                .map(Producto::precioFinal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public List<String> nombresEnviables() {
        return productos.stream()
                .filter(p -> p instanceof Enviable)
                .map(Producto::getNombre)
                .toList();
    }

    public List<Producto> masCarosQue(BigDecimal limite) {
        return productos.stream()
                .filter(p -> p.precioFinal().compareTo(limite) > 0)
                .toList();
    }
}
