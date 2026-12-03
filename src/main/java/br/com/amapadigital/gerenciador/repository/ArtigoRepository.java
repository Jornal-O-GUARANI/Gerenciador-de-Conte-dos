package br.com.amapadigital.gerenciador.repository;

import br.com.amapadigital.gerenciador.model.Artigo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ArtigoRepository extends JpaRepository<Artigo, Long> {
    Optional<Artigo> findByTituloArtigo(String tituloArtigo);
    List<Artigo> findByIdArticulista(Long idArticulista);
}
