package cl.patrones.examen.descuentos.decorator;

import cl.patrones.examen.productos.domain.Producto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProductoConDescuentoTest {
    @Mock
    private Producto producto;
    @Test
    void debeRetornarElMontoDeDescuento() {
        when(producto.getPrecioLista()).thenReturn(100_000L);

        ProductoConDescuento productoDecorado =
                new ProductoConDescuento(producto, 6_000L);

        assertEquals(6_000L, productoDecorado.getDescuento());
    }

    @Test
    void debeCalcularElPrecioFinalRestandoElDescuento() {
        when(producto.getPrecioLista()).thenReturn(100_000L);

        ProductoConDescuento productoDecorado =
                new ProductoConDescuento(producto, 6_000L);

        assertEquals(94_000L, productoDecorado.getPrecioFinal());
    }

    @Test
    void debeMantenerPrecioFinalCuandoDescuentoEsCero() {
        when(producto.getPrecioLista()).thenReturn(100_000L);

        ProductoConDescuento productoDecorado =
                new ProductoConDescuento(producto, 0L);

        assertEquals(0L, productoDecorado.getDescuento());
        assertEquals(100_000L, productoDecorado.getPrecioFinal());
    }

    @Test
    void debeAceptarDescuentoIgualAlPrecioDelProducto() {
        when(producto.getPrecioLista()).thenReturn(100_000L);

        ProductoConDescuento productoDecorado =
                new ProductoConDescuento(producto, 100_000L);

        assertEquals(0L, productoDecorado.getPrecioFinal());
    }

    @Test
    void debeRechazarDescuentoNegativo() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new ProductoConDescuento(producto, -1L)
        );
    }

    @Test
    void debeRechazarDescuentoMayorAlPrecioDelProducto() {
        when(producto.getPrecioLista()).thenReturn(100_000L);

        assertThrows(
                IllegalArgumentException.class,
                () -> new ProductoConDescuento(producto, 100_001L)
        );
    }
}
