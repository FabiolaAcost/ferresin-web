package cl.patrones.examen.descuentos.config;

import cl.patrones.examen.descuentos.service.CalculadorDescuento;
import cl.patrones.examen.descuentos.strategy.DescuentoEmpleado;
import cl.patrones.examen.descuentos.strategy.DescuentoPorDiaCategoria;
import cl.patrones.examen.descuentos.strategy.EstrategiaDescuento;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.DayOfWeek;
import java.util.List;

@Configuration
public class DescuentoConfig {
    @Bean
    public EstrategiaDescuento descuentoCompresoresLunes() {
        return new DescuentoPorDiaCategoria(
                DayOfWeek.MONDAY,
                "Compresores de aire",
                6
        );
    }

    @Bean
    public EstrategiaDescuento descuentoEsmerilesMartes() {
        return new DescuentoPorDiaCategoria(
                DayOfWeek.TUESDAY,
                "Esmeriles angulares",
                8
        );
    }

    @Bean
    public EstrategiaDescuento descuentoTaladrosMiercoles() {
        return new DescuentoPorDiaCategoria(
                DayOfWeek.WEDNESDAY,
                "Taladros percutores",
                10
        );
    }

    @Bean
    public EstrategiaDescuento descuentoEmpleado() {
        return new DescuentoEmpleado();
    }

    @Bean
    public CalculadorDescuento calculadorDescuento(
            List<EstrategiaDescuento> estrategias
    ) {
        return new CalculadorDescuento(estrategias);
    }
}
