package cl.patrones.examen.descuentos.service;

import cl.patrones.examen.descuentos.domain.ContextoDescuento;
import cl.patrones.examen.descuentos.strategy.EstrategiaDescuento;
import cl.patrones.examen.productos.domain.Producto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.DayOfWeek;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CalculadorDescuentoTest {
    @Mock
    private Producto producto;
    @Mock
    private EstrategiaDescuento estrategiaDiaCategoria;
    @Mock
    private EstrategiaDescuento estrategiaEmpleado;
    private final ContextoDescuento contexto =
            new ContextoDescuento(
                    DayOfWeek.MONDAY,
                    true
            );

    @Test
    void debeSeleccionarElDescuentoMayor() {
        when(estrategiaDiaCategoria
                .calcularDescuento(producto, contexto))
                .thenReturn(6_000L);

        when(estrategiaEmpleado
                .calcularDescuento(producto, contexto))
                .thenReturn(5_000L);

        CalculadorDescuento calculador =
                new CalculadorDescuento(
                        List.of(
                                estrategiaDiaCategoria,
                                estrategiaEmpleado
                        )
                );

        Long resultado =
                calculador.calcularMayorDescuento(
                        producto,
                        contexto
                );

        assertEquals(6_000L, resultado);
    }

    @Test
    void noDebeSumarLosDescuentos() {
        when(estrategiaDiaCategoria
                .calcularDescuento(producto, contexto))
                .thenReturn(10_000L);

        when(estrategiaEmpleado
                .calcularDescuento(producto, contexto))
                .thenReturn(5_000L);

        CalculadorDescuento calculador =
                new CalculadorDescuento(
                        List.of(
                                estrategiaDiaCategoria,
                                estrategiaEmpleado
                        )
                );

        Long resultado =
                calculador.calcularMayorDescuento(
                        producto,
                        contexto
                );

        assertEquals(10_000L, resultado);
    }

    @Test
    void debeRetornarCeroCuandoNingunaEstrategiaAplica() {
        when(estrategiaDiaCategoria
                .calcularDescuento(producto, contexto))
                .thenReturn(0L);

        when(estrategiaEmpleado
                .calcularDescuento(producto, contexto))
                .thenReturn(0L);

        CalculadorDescuento calculador =
                new CalculadorDescuento(
                        List.of(
                                estrategiaDiaCategoria,
                                estrategiaEmpleado
                        )
                );

        Long resultado =
                calculador.calcularMayorDescuento(
                        producto,
                        contexto
                );

        assertEquals(0L, resultado);
    }

    @Test
    void debeRetornarCeroCuandoNoHayEstrategias() {
        CalculadorDescuento calculador =
                new CalculadorDescuento(List.of());

        Long resultado =
                calculador.calcularMayorDescuento(
                        producto,
                        contexto
                );

        assertEquals(0L, resultado);
    }

    @Test
    void debeEjecutarTodasLasEstrategias() {
        when(estrategiaDiaCategoria
                .calcularDescuento(producto, contexto))
                .thenReturn(6_000L);

        when(estrategiaEmpleado
                .calcularDescuento(producto, contexto))
                .thenReturn(5_000L);

        CalculadorDescuento calculador =
                new CalculadorDescuento(
                        List.of(
                                estrategiaDiaCategoria,
                                estrategiaEmpleado
                        )
                );

        calculador.calcularMayorDescuento(
                producto,
                contexto
        );

        verify(estrategiaDiaCategoria)
                .calcularDescuento(producto, contexto);

        verify(estrategiaEmpleado)
                .calcularDescuento(producto, contexto);
    }
}
