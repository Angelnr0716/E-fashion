package co.edu.sena.adso.efashion.servicio;

import co.edu.sena.adso.efashion.modelo.Genero;
import co.edu.sena.adso.efashion.modelo.Producto;
import co.edu.sena.adso.efashion.modelo.TipoPrenda;
import co.edu.sena.adso.efashion.repositorio.ProductoRepository;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * Servicio de consulta del catálogo público mostrado en la página de inicio.
 */
@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    /**
     * Lista las prendas activas aplicando opcionalmente filtros por tipo y género.
     */
    public List<Producto> listarActivos(TipoPrenda tipo, Genero genero) {
        if (tipo != null && genero != null) {
            return productoRepository.findByActivoTrueAndTipoAndGeneroOrderByIdAsc(tipo, genero);
        }
        if (tipo != null) {
            return productoRepository.findByActivoTrueAndTipoOrderByIdAsc(tipo);
        }
        if (genero != null) {
            return productoRepository.findByActivoTrueAndGeneroOrderByIdAsc(genero);
        }
        return productoRepository.findByActivoTrueOrderByIdAsc();
    }

    public TipoPrenda parsearTipo(String valor) {
        return parsearEnum(TipoPrenda.class, valor);
    }

    public Genero parsearGenero(String valor) {
        return parsearEnum(Genero.class, valor);
    }

    private <E extends Enum<E>> E parsearEnum(Class<E> enumClass, String valor) {
        if (valor == null || valor.isBlank()) {
            return null;
        }
        try {
            return Enum.valueOf(enumClass, valor.trim().toUpperCase());
        } catch (IllegalArgumentException ex) {
            return null;
        }
    }
}
