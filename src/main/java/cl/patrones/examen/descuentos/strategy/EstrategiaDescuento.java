package cl.patrones.examen.descuentos.strategy;

import cl.patrones.examen.descuentos.domain.ContextoDescuento;
import cl.patrones.examen.productos.domain.Producto;

public interface EstrategiaDescuento {
    Long calcularDescuento(
            Producto producto,
            ContextoDescuento contexto
    );
}
