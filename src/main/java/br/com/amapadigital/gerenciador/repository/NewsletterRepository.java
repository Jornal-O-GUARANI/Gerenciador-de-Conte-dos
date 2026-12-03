package br.com.amapadigital.gerenciador.repository;
import br.com.amapadigital.gerenciador.model.NewsletterInscrito;
import org.springframework.data.jpa.repository.JpaRepository;
public interface NewsletterRepository extends JpaRepository<NewsletterInscrito,Long> {}
