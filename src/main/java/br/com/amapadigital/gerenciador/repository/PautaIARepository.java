package br.com.amapadigital.gerenciador.repository;

import br.com.amapadigital.gerenciador.model.PautaIA;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PautaIARepository extends JpaRepository<PautaIA, Long> {
    List<PautaIA> findByStatusOrderByCriadoEmDesc(String status);
}
