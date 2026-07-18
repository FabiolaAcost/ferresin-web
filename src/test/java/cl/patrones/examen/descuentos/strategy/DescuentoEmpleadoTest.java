package cl.patrones.examen.descuentos.strategy;

import cl.patrones.examen.descuentos.domain.ContextoDescuento;
import cl.patrones.examen.productos.domain.Producto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.DayOfWeek;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class DescuentoEmpleadoTest {
    @Mock
    private Producto producto;

    private final DescuentoEmpleado estrategia =
            new DescuentoEmpleado();

    @Test
    void debeAplicarCincoPorCientoCuandoUsuarioEsEmpleado() {
        when(producto.getPrecioLista()).thenReturn(100_000L);

        ContextoDescuento contexto =
                new ContextoDescuento(
                        DayOfWeek.FRIDAY,
                        true
                );

        Long resultado =
                estrategia.calcularDescuento(producto, contexto);

        assertEquals(5_000L, resultado);
    }

    @Test
    void noDebeAplicarDescuentoCuandoUsuarioNoEsEmpleado() {
        ContextoDescuento contexto =
                new ContextoDescuento(
                        DayOfWeek.FRIDAY,
                        false
                );

        Long resultado =
                estrategia.calcularDescuento(producto, contexto);

        assertEquals(0L, resultado);
    }

    @Test
    void noDebeAplicarDescuentoCuandoPrecioEsCero() {
        when(producto.getPrecioLista()).thenReturn(0L);

        ContextoDescuento contexto =
                new ContextoDescuento(
                        DayOfWeek.MONDAY,
                        true
                );

        Long resultado =
                estrategia.calcularDescuento(producto, contexto);

        assertEquals(0L, resultado);
    }

    @Test
    void noDebeAplicarDescuentoCuandoPrecioEsNegativo() {
        when(producto.getPrecioLista()).thenReturn(-1L);

        ContextoDescuento contexto =
                new ContextoDescuento(
                        DayOfWeek.MONDAY,
                        true
                );

        Long resultado =
                estrategia.calcularDescuento(producto, contexto);

        assertEquals(0L, resultado);
    }

    @Test
    void noDebeAplicarDescuentoCuandoProductoEsNulo() {
        ContextoDescuento contexto =
                new ContextoDescuento(
                        DayOfWeek.MONDAY,
                        true
                );

        Long resultado =
                estrategia.calcularDescuento(null, contexto);

        assertEquals(0L, resultado);
    }

    @Test
    void noDebeAplicarDescuentoCuandoContextoEsNulo() {
        Long resultado =
                estrategia.calcularDescuento(producto, null);

        assertEquals(0L, resultado);
    }
}
