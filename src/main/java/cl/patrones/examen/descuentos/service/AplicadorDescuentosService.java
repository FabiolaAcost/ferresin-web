package cl.patrones.examen.descuentos.service;

import cl.patrones.examen.descuentos.decorator.ProductoConDescuento;
import cl.patrones.examen.descuentos.domain.ContextoDescuento;
import cl.patrones.examen.productos.domain.Producto;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class AplicadorDescuentosService {
    private final CalculadorDescuento calculadorDescuento;

    public AplicadorDescuentosService(
            CalculadorDescuento calculadorDescuento
    ) {
        this.calculadorDescuento = calculadorDescuento;
    }

    public List<Producto> aplicarDescuentos(
            List<? extends Producto> productos,
            ContextoDescuento contexto
    ) {
        Objects.requireNonNull(
                productos,
                "La lista de productos no puede ser nula"
        );

        Objects.requireNonNull(
                contexto,
                "El contexto de descuento no puede ser nulo"
        );

        return productos.stream()
                .map(producto -> aplicarDescuento(producto, contexto))
                .toList();
    }

    private Producto aplicarDescuento(
            Producto producto,
            ContextoDescuento contexto
    ) {
        Long mayorDescuento =
                calculadorDescuento.calcularMayorDescuento(
                        producto,
                        contexto
                );

        return new ProductoConDescuento(
                producto,
                mayorDescuento
        );
    }

}
