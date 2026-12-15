package co.edu.sena.adso.efashion.repositorio;

import co.edu.sena.adso.efashion.modelo.Genero;
import co.edu.sena.adso.efashion.modelo.Producto;
import co.edu.sena.adso.efashion.modelo.TipoPrenda;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio de acceso a datos para prendas activas en el catálogo.
 */
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    List<Producto> findByActivoTrueOrderByIdAsc();

    List<Producto> findByActivoTrueAndTipoOrderByIdAsc(TipoPrenda tipo);

    List<Producto> findByActivoTrueAndGeneroOrderByIdAsc(Genero genero);

    List<Producto> findByActivoTrueAndTipoAndGeneroOrderByIdAsc(TipoPrenda tipo, Genero genero);
}
