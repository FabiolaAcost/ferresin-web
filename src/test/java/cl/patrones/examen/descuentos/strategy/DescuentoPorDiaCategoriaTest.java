package cl.patrones.examen.descuentos.strategy;

import cl.patrones.examen.descuentos.domain.ContextoDescuento;
import cl.patrones.examen.productos.domain.Categoria;
import cl.patrones.examen.productos.domain.Producto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.DayOfWeek;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class DescuentoPorDiaCategoriaTest {
    @Mock
    private Producto producto;
    @Mock
    private Categoria categoria;
    private void configurarProducto(String nombreCategoria) {
        when(producto.getCategoria()).thenReturn(categoria);
        when(categoria.getNombre()).thenReturn(nombreCategoria);
        when(producto.getPrecioLista()).thenReturn(100_000L);
    }

    @ParameterizedTest
    @MethodSource("promocionesValidas")
    void debeAplicarDescuentoCuandoCoincidenDiaYCategoria(
            DayOfWeek dia,
            String nombreCategoria,
            int porcentaje,
            Long descuentoEsperado
    ) {
        configurarProducto(nombreCategoria);

        DescuentoPorDiaCategoria estrategia =
                new DescuentoPorDiaCategoria(
                        dia,
                        nombreCategoria,
                        porcentaje
                );

        ContextoDescuento contexto =
                new ContextoDescuento(dia, false);

        Long resultado =
                estrategia.calcularDescuento(producto, contexto);

        assertEquals(descuentoEsperado, resultado);
    }

    static Stream<Arguments> promocionesValidas() {
        return Stream.of(
                Arguments.of(
                        DayOfWeek.MONDAY,
                        "Compresores de aire",
                        6,
                        6_000L
                ),
                Arguments.of(
                        DayOfWeek.TUESDAY,
                        "Esmeriles angulares",
                        8,
                        8_000L
                ),
                Arguments.of(
                        DayOfWeek.WEDNESDAY,
                        "Taladros percutores",
                        10,
                        10_000L
                )
        );
    }

    @Test
    void noDebeAplicarDescuentoCuandoElDiaNoCoincide() {
        configurarProducto("Compresores de aire");

        DescuentoPorDiaCategoria estrategia =
                new DescuentoPorDiaCategoria(
                        DayOfWeek.MONDAY,
                        "Compresores de aire",
                        6
                );

        ContextoDescuento contexto =
                new ContextoDescuento(
                        DayOfWeek.TUESDAY,
                        false
                );

        Long resultado =
                estrategia.calcularDescuento(producto, contexto);

        assertEquals(0L, resultado);
    }

    @Test
    void noDebeAplicarDescuentoCuandoLaCategoriaNoCoincide() {
        configurarProducto("Taladros percutores");

        DescuentoPorDiaCategoria estrategia =
                new DescuentoPorDiaCategoria(
                        DayOfWeek.MONDAY,
                        "Compresores de aire",
                        6
                );

        ContextoDescuento contexto =
                new ContextoDescuento(
                        DayOfWeek.MONDAY,
                        false
                );

        Long resultado =
                estrategia.calcularDescuento(producto, contexto);

        assertEquals(0L, resultado);
    }

    @Test
    void debeAceptarPorcentajeLimiteCero() {
        configurarProducto("Compresores de aire");

        DescuentoPorDiaCategoria estrategia =
                new DescuentoPorDiaCategoria(
                        DayOfWeek.MONDAY,
                        "Compresores de aire",
                        0
                );

        ContextoDescuento contexto =
                new ContextoDescuento(
                        DayOfWeek.MONDAY,
                        false
                );

        Long resultado =
                estrategia.calcularDescuento(producto, contexto);

        assertEquals(0L, resultado);
    }

    @Test
    void debeAceptarPorcentajeLimiteCien() {
        configurarProducto("Compresores de aire");

        DescuentoPorDiaCategoria estrategia =
                new DescuentoPorDiaCategoria(
                        DayOfWeek.MONDAY,
                        "Compresores de aire",
                        100
                );

        ContextoDescuento contexto =
                new ContextoDescuento(
                        DayOfWeek.MONDAY,
                        false
                );

        Long resultado =
                estrategia.calcularDescuento(producto, contexto);

        assertEquals(100_000L, resultado);
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 101})
    void debeRechazarPorcentajesFueraDeLosLimites(
            int porcentajeInvalido
    ) {
        assertThrows(
                IllegalArgumentException.class,
                () -> new DescuentoPorDiaCategoria(
                        DayOfWeek.MONDAY,
                        "Compresores de aire",
                        porcentajeInvalido
                )
        );
    }
}
