package br.com.amapadigital.gerenciador.repository;

import br.com.amapadigital.gerenciador.model.Noticia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface NoticiaRepository extends JpaRepository<Noticia, Long> {
    @org.springframework.data.jpa.repository.Query("select count(n)>0 from Noticia n where (n.slug=:slug or n.complemento.enderecoLegado=:slug) and n.id<>:id")
    boolean existsBySlugAndIdNot(@org.springframework.data.repository.query.Param("slug") String slug,@org.springframework.data.repository.query.Param("id") Long id);
    Optional<Noticia> findBySlug(String slug);
    List<Noticia> findByTipoOrderByDataDesc(Integer tipo);
}
