package br.com.amapadigital.gerenciador.repository;
import br.com.amapadigital.gerenciador.model.AutorNoticia;
import org.springframework.data.jpa.repository.JpaRepository;
public interface AutorNoticiaRepository extends JpaRepository<AutorNoticia,Long> {
    boolean existsBySlugAndIdNot(String slug,Long id);
    boolean existsByIdAndAtivoTrue(Long id);
}
