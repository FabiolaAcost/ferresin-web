package cl.patrones.examen.descuentos.service;

import cl.patrones.examen.descuentos.domain.ContextoDescuento;
import cl.patrones.examen.descuentos.strategy.EstrategiaDescuento;
import cl.patrones.examen.productos.domain.Producto;

import java.util.List;
import java.util.Objects;

public class CalculadorDescuento {
    private final List<EstrategiaDescuento> estrategias;

    public CalculadorDescuento(List<EstrategiaDescuento> estrategias) {
        Objects.requireNonNull(
                estrategias,
                "La lista de estrategias no puede ser nula"
        );

        this.estrategias = List.copyOf(estrategias);
    }

    public Long calcularMayorDescuento(
            Producto producto,
            ContextoDescuento contexto
    ) {
        return estrategias.stream()
                .map(estrategia ->
                        estrategia.calcularDescuento(producto, contexto)
                )
                .filter(Objects::nonNull)
                .mapToLong(Long::longValue)
                .max()
                .orElse(0L);
    }
}
