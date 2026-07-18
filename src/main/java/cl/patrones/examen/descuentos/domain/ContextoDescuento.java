package cl.patrones.examen.descuentos.domain;

import java.time.DayOfWeek;

public record ContextoDescuento(
        DayOfWeek diaSemana,
        boolean empleado
) {
}
