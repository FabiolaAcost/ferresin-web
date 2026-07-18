package cl.patrones.examen.productos.controller;

import cl.patrones.examen.descuentos.domain.ContextoDescuento;
import cl.patrones.examen.descuentos.service.AplicadorDescuentosService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import cl.patrones.examen.productos.service.ProductoService;

import java.time.LocalDate;

@Controller
public class AppController {
	
	private ProductoService productoService;
	private final AplicadorDescuentosService aplicadorDescuentosService;
	
	public AppController(ProductoService productoService,AplicadorDescuentosService aplicadorDescuentosService) {
		super();
		this.productoService = productoService;
		this.aplicadorDescuentosService = aplicadorDescuentosService;
	}

	@GetMapping("/")
	String inicio(Model model) {
		var productos = productoService.getProductos();

		ContextoDescuento contexto = new ContextoDescuento(
				LocalDate.now().getDayOfWeek(),
				esEmpleado()
		);

		var productosConDescuento =
				aplicadorDescuentosService.aplicarDescuentos(
						productos,
						contexto
				);

		model.addAttribute("productos", productosConDescuento);
		return "inicio";
	}

	private boolean esEmpleado() {

		Authentication authentication =
				SecurityContextHolder
						.getContext()
						.getAuthentication();

		if (authentication == null) {
			return false;
		}

		return authentication.getAuthorities()
				.stream()
				.anyMatch(autoridad ->
						autoridad.getAuthority()
								.equals("ROLE_EMPLEADO")
				);
	}

}
