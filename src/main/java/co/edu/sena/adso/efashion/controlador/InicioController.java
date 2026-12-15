package co.edu.sena.adso.efashion.controlador;

import co.edu.sena.adso.efashion.modelo.Genero;
import co.edu.sena.adso.efashion.modelo.Producto;
import co.edu.sena.adso.efashion.modelo.TipoPrenda;
import co.edu.sena.adso.efashion.servicio.ProductoService;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Controlador principal de la página de inicio (Home Page) de E-Fashion.
 */
@Controller
public class InicioController {

    private final ProductoService productoService;

    public InicioController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping("/")
    public String inicio(
            @RequestParam(required = false) String tipo,
            @RequestParam(required = false) String genero,
            Model model) {
        TipoPrenda tipoFiltro = productoService.parsearTipo(tipo);
        Genero generoFiltro = productoService.parsearGenero(genero);
        List<Producto> productos = productoService.listarActivos(tipoFiltro, generoFiltro);

        model.addAttribute("productos", productos);
        model.addAttribute("tipos", TipoPrenda.values());
        model.addAttribute("generos", Genero.values());
        model.addAttribute("tipoSeleccionado", tipoFiltro);
        model.addAttribute("generoSeleccionado", generoFiltro);
        return "index";
    }
}
