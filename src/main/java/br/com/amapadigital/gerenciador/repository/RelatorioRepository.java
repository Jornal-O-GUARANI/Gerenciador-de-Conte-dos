package br.com.amapadigital.gerenciador.repository;
import br.com.amapadigital.gerenciador.model.Noticia;
import org.springframework.data.repository.Repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDateTime;
import java.util.List;
public interface RelatorioRepository extends Repository<Noticia,Long> {
    interface Resumo { Long getTotal(); Long getComFoto(); }
    interface PorEditoria { Integer getTipo(); Long getTotal(); }
    @Query("select count(n) as total, coalesce(sum(case when n.imagemPrincipal is not null and n.imagemPrincipal <> '' then 1 else 0 end),0) as comFoto from Noticia n where coalesce(n.criadoEm,n.data) between :inicio and :fim")
    Resumo resumo(@Param("inicio") LocalDateTime inicio,@Param("fim") LocalDateTime fim);
    @Query("select n.tipo as tipo,count(n) as total from Noticia n where coalesce(n.criadoEm,n.data) between :inicio and :fim group by n.tipo order by count(n) desc")
    List<PorEditoria> porEditoria(@Param("inicio") LocalDateTime inicio,@Param("fim") LocalDateTime fim);
}
