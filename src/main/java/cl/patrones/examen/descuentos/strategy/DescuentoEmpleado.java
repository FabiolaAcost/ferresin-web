package cl.patrones.examen.descuentos.strategy;

import cl.patrones.examen.descuentos.domain.ContextoDescuento;
import cl.patrones.examen.productos.domain.Producto;

public class DescuentoEmpleado implements EstrategiaDescuento{
    private static final int PORCENTAJE_DESCUENTO = 5;
    @Override
    public Long calcularDescuento(Producto producto, ContextoDescuento contexto) {
        if (producto == null
                || contexto == null
                || !contexto.empleado()
                || producto.getPrecioLista() == null
                || producto.getPrecioLista() <= 0) {

            return 0L;
        }

        return producto.getPrecioLista()
                * PORCENTAJE_DESCUENTO
                / 100;
    }
}
