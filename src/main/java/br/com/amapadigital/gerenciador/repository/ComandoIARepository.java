package br.com.amapadigital.gerenciador.repository;
import br.com.amapadigital.gerenciador.model.ComandoIA;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.*;
public interface ComandoIARepository extends JpaRepository<ComandoIA,Long> {
    List<ComandoIA> findByIdUsuarioOrderByOrdemAscIdAsc(Long idUsuario);
    Optional<ComandoIA> findByIdAndIdUsuario(Long id,Long idUsuario);
    @Query("select coalesce(max(c.ordem),0) from ComandoIA c where c.idUsuario=:usuario")
    int ultimaOrdem(@Param("usuario") Long usuario);
}
