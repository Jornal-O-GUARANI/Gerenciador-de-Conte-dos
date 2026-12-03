package br.com.amapadigital.gerenciador.repository;
import br.com.amapadigital.gerenciador.model.Impresso;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ImpressoRepository extends JpaRepository<Impresso,Long> {
}
