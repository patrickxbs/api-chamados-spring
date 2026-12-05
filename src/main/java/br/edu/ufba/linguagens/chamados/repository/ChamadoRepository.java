package br.edu.ufba.linguagens.chamados.repository;

import br.edu.ufba.linguagens.chamados.model.Chamado;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ChamadoRepository extends JpaRepository<Chamado, Long> {
    List<Chamado> findAllByOrderByIdAsc();
    List<Chamado> findBySetorContainingIgnoreCaseOrderByIdAsc(String setor);
    List<Chamado> findByPrioridadeOrderByIdAsc(Chamado.Prioridade prioridade);
    List<Chamado> findByTituloContainingIgnoreCaseOrderByIdAsc(String titulo);
    List<Chamado> findByPrioridadeAndStatusNotOrderByIdAsc(Chamado.Prioridade prioridade, Chamado.Status status);
    long countByStatus(Chamado.Status status);
}
