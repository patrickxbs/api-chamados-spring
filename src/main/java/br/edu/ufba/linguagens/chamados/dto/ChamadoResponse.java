package br.edu.ufba.linguagens.chamados.dto;

import br.edu.ufba.linguagens.chamados.model.Chamado;

public record ChamadoResponse(
        Long id,
        String titulo,
        String solicitante,
        String setor,
        Chamado.Prioridade prioridade,
        Chamado.Status status) {

    public static ChamadoResponse from(Chamado chamado) {
        return new ChamadoResponse(chamado.getId(), chamado.getTitulo(), chamado.getSolicitante(),
                chamado.getSetor(), chamado.getPrioridade(), chamado.getStatus());
    }
}
