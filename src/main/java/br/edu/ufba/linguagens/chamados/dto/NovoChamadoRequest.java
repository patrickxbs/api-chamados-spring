package br.edu.ufba.linguagens.chamados.dto;

import br.edu.ufba.linguagens.chamados.model.Chamado;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record NovoChamadoRequest(
        @NotBlank @Size(max = 200) String titulo,
        @NotBlank @Size(max = 120) String solicitante,
        @NotBlank @Size(max = 100) String setor,
        @NotNull Chamado.Prioridade prioridade,
        @NotNull Chamado.Status status) {
}
