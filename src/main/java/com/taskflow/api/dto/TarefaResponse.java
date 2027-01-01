package com.taskflow.api.dto;

import java.time.LocalDate;

import com.taskflow.api.model.Tarefa;

public record TarefaResponse (
    Long id,
    String titulo,
    String status,
    String prioridade,
    LocalDate dataLimite,
    Long projetoId
) {
    public static TarefaResponse fromTarefa (Tarefa tarefa) {
        return new TarefaResponse(
            tarefa.getId(),
            tarefa.getTitulo(),
            tarefa.getStatus().name(),
            tarefa.getPrioridade().name(),
            tarefa.getDataLimite(),
            tarefa.getProjeto().getId()
        );
    }
}
