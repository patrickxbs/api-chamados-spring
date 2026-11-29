package br.edu.ufba.linguagens.chamados.service;

import br.edu.ufba.linguagens.chamados.model.Chamado;
import br.edu.ufba.linguagens.chamados.dto.NovoChamadoRequest;
import br.edu.ufba.linguagens.chamados.dto.ChamadoResponse;
import br.edu.ufba.linguagens.chamados.dto.ResumoChamadosResponse;
import br.edu.ufba.linguagens.chamados.repository.ChamadoRepository;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Locale;

@Service
@Transactional(readOnly = true)
public class ChamadoService {
    private final ChamadoRepository repository;

    public ChamadoService(ChamadoRepository repository) { this.repository = repository; }

    public List<ChamadoResponse> listarTodos() {
        return repository.findAllByOrderByIdAsc().stream().map(ChamadoResponse::from).toList();
    }

    public ChamadoResponse buscarPorId(long id) {
        Chamado chamado = repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Chamado não encontrado"));
        return ChamadoResponse.from(chamado);
    }

    public List<ChamadoResponse> buscarPorSetor(String nome) {
        return repository.findBySetorContainingIgnoreCaseOrderByIdAsc(nome).stream()
                .map(ChamadoResponse::from).toList();
    }

    public List<ChamadoResponse> buscarPorPrioridade(String nivel) {
        try {
            return repository.findByPrioridadeOrderByIdAsc(Chamado.Prioridade.valueOf(nivel.toUpperCase(Locale.ROOT)))
                    .stream().map(ChamadoResponse::from).toList();
        } catch (IllegalArgumentException exception) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Prioridade deve ser BAIXA, MEDIA ou ALTA");
        }
    }

    public List<ChamadoResponse> buscarPorTitulo(String titulo) {
        return repository.findByTituloContainingIgnoreCaseOrderByIdAsc(titulo).stream()
                .map(ChamadoResponse::from).toList();
    }

    public List<ChamadoResponse> listarCriticos() {
        return repository.findByPrioridadeAndStatusNotOrderByIdAsc(Chamado.Prioridade.ALTA, Chamado.Status.RESOLVIDO)
                .stream().map(ChamadoResponse::from).toList();
    }

    public ResumoChamadosResponse obterResumo() {
        return new ResumoChamadosResponse(repository.countByStatus(Chamado.Status.ABERTO),
                repository.countByStatus(Chamado.Status.EM_ANDAMENTO),
                repository.countByStatus(Chamado.Status.RESOLVIDO), repository.count());
    }

    @Transactional
    public ChamadoResponse cadastrar(NovoChamadoRequest chamadoRequest) {
        Chamado salvo = repository.save(new Chamado(chamadoRequest.titulo(), chamadoRequest.solicitante(), chamadoRequest.setor(), chamadoRequest.prioridade(), chamadoRequest.status()));
        return ChamadoResponse.from(salvo);
    }

    @Transactional
    public ChamadoResponse atualizar(long id, NovoChamadoRequest dados) {
        Chamado chamado = repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Chamado não encontrado"));

        chamado.setTitulo(dados.titulo());
        chamado.setSolicitante(dados.solicitante());
        chamado.setSetor(dados.setor());
        chamado.setPrioridade(dados.prioridade());
        chamado.setStatus(dados.status());
        return ChamadoResponse.from(repository.save(chamado));
    }

    @Transactional
    public void excluir(long id) {
        Chamado chamado = repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Chamado não encontrado"));
        repository.delete(chamado);
    }
}
