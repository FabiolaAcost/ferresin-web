package cl.patrones.examen.descuentos.decorator;

import cl.patrones.examen.productos.domain.Producto;

public class ProductoConDescuento extends ProductoDecorator{
    private final long descuento;

    public ProductoConDescuento(
            Producto producto,
            Long descuento
    ) {
        super(producto);

        if (descuento == null || descuento < 0) {
            throw new IllegalArgumentException(
                    "El descuento no puede ser nulo ni negativo"
            );
        }

        if (producto.getPrecioLista() == null) {
            throw new IllegalArgumentException(
                    "El precio de lista no puede ser nulo"
            );
        }

        if (descuento > producto.getPrecioLista()) {
            throw new IllegalArgumentException(
                    "El descuento no puede superar el precio del producto"
            );
        }

        this.descuento = descuento;
    }

    @Override
    public Long getDescuento() {
        return descuento;
    }

    @Override
    public Long getPrecioFinal() {
        return getPrecioLista() - descuento;
    }
}
