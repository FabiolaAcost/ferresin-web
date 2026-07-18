package cl.patrones.examen.descuentos.strategy;

import cl.patrones.examen.descuentos.domain.ContextoDescuento;
import cl.patrones.examen.productos.domain.Producto;

import java.time.DayOfWeek;
import java.util.Objects;

public class DescuentoPorDiaCategoria implements EstrategiaDescuento{
    private final DayOfWeek diaAplicacion;
    private final String categoriaAplicable;
    private final int porcentaje;
    public DescuentoPorDiaCategoria(
            DayOfWeek diaAplicacion,
            String categoriaAplicable,
            int porcentaje
    ) {
        this.diaAplicacion = Objects.requireNonNull(
                diaAplicacion,
                "El día de aplicación no puede ser nulo"
        );

        Objects.requireNonNull(
                categoriaAplicable,
                "La categoría no puede ser nula"
        );

        if (categoriaAplicable.isBlank()) {
            throw new IllegalArgumentException(
                    "La categoría no puede estar vacía"
            );
        }

        if (porcentaje < 0 || porcentaje > 100) {
            throw new IllegalArgumentException(
                    "El porcentaje debe estar entre 0 y 100"
            );
        }

        this.categoriaAplicable = categoriaAplicable.trim();
        this.porcentaje = porcentaje;
    }
    @Override
    public Long calcularDescuento(Producto producto, ContextoDescuento contexto) {
        if (producto == null
                || contexto == null
                || producto.getCategoria() == null
                || producto.getCategoria().getNombre() == null
                || producto.getPrecioLista() == null
                || producto.getPrecioLista() <= 0) {

            return 0L;
        }

        boolean coincideDia =
                diaAplicacion == contexto.diaSemana();

        boolean coincideCategoria =
                categoriaAplicable.equalsIgnoreCase(
                        producto.getCategoria().getNombre().trim()
                );

        if (!coincideDia || !coincideCategoria) {
            return 0L;
        }

        return producto.getPrecioLista() * porcentaje / 100;
    }
}
