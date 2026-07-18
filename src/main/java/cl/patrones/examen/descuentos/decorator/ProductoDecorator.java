package cl.patrones.examen.descuentos.decorator;

import cl.patrones.examen.productos.domain.Categoria;
import cl.patrones.examen.productos.domain.Producto;

import java.util.Objects;

public abstract class ProductoDecorator implements Producto{
    protected final Producto producto;
    protected ProductoDecorator(Producto producto){
        this.producto = Objects.requireNonNull(
                producto,
                "El producto no puede ser nulo"
        );
    }

    @Override
    public String getSku() {
        return producto.getSku();
    }

    @Override
    public String getNombre() {
        return producto.getNombre();
    }

    @Override
    public String getImagen() {
        return producto.getImagen();
    }

    @Override
    public Long getCosto() {
        return producto.getCosto();
    }

    @Override
    public Long getPrecioLista() {
        return producto.getPrecioLista();
    }

    @Override
    public Long getDescuento() {
        return producto.getDescuento();
    }

    @Override
    public Long getPrecioFinal() {
        return producto.getPrecioFinal();
    }

    @Override
    public Categoria getCategoria() {
        return producto.getCategoria();
    }
}
