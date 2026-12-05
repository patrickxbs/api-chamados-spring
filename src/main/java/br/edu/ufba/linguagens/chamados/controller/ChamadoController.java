package br.edu.ufba.linguagens.chamados.controller;

import br.edu.ufba.linguagens.chamados.dto.ChamadoResponse;
import br.edu.ufba.linguagens.chamados.dto.NovoChamadoRequest;
import br.edu.ufba.linguagens.chamados.dto.ResumoChamadosResponse;
import br.edu.ufba.linguagens.chamados.service.ChamadoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chamados")
public class ChamadoController {
    private final ChamadoService service;

    public ChamadoController(ChamadoService service) { this.service = service; }

    @GetMapping
    public ResponseEntity<List<ChamadoResponse>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ChamadoResponse> buscarPorId(@PathVariable long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @GetMapping("/setor")
    public ResponseEntity<List<ChamadoResponse>> buscarPorSetor(@RequestParam String nome) {
        return ResponseEntity.ok(service.buscarPorSetor(nome));
    }

    @GetMapping("/prioridade")
    public ResponseEntity<List<ChamadoResponse>> buscarPorPrioridade(@RequestParam String nivel) {
        return ResponseEntity.ok(service.buscarPorPrioridade(nivel));
    }

    @GetMapping("/busca")
    public ResponseEntity<List<ChamadoResponse>> buscarPorTitulo(@RequestParam("texto") String titulo) {
        return ResponseEntity.ok(service.buscarPorTitulo(titulo));
    }

    @GetMapping("/criticos")
    public ResponseEntity<List<ChamadoResponse>> listarCriticos() {
        return ResponseEntity.ok(service.listarCriticos());
    }

    @GetMapping("/resumo")
    public ResponseEntity<ResumoChamadosResponse> obterResumo() {
        return ResponseEntity.ok(service.obterResumo());
    }

    @PostMapping
    public ResponseEntity<ChamadoResponse> cadastrar(@Valid @RequestBody NovoChamadoRequest novo) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.cadastrar(novo));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ChamadoResponse> atualizar(@PathVariable long id, @Valid @RequestBody NovoChamadoRequest dados) {
        return ResponseEntity.ok(service.atualizar(id, dados));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
