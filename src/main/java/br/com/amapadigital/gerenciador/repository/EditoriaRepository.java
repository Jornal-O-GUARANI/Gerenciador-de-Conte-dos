package br.com.amapadigital.gerenciador.repository;
import br.com.amapadigital.gerenciador.model.Editoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.*;
public interface EditoriaRepository extends JpaRepository<Editoria,Integer> {
    Page<Editoria> findByAtivaTrue(Pageable page);
    boolean existsByIdAndAtivaTrue(Integer id);
    boolean existsBySlugAndIdNot(String slug,Integer id);
    boolean existsByNomeIgnoreCaseAndIdNot(String nome,Integer id);
}
