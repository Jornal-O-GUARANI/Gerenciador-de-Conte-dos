package br.com.amapadigital.gerenciador.repository;

import br.com.amapadigital.gerenciador.model.Articulista;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ArticulistaRepository extends JpaRepository<Articulista, Long> {
    Optional<Articulista> findByNomeArticulista(String nomeArticulista);
}
