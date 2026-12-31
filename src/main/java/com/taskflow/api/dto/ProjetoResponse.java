package com.taskflow.api.dto;

import com.taskflow.api.model.Projeto;

public record ProjetoResponse(
    Long id,
    String titulo,
    String descricao,
    Long usuarioId
) {
    public static ProjetoResponse fromProjeto(Projeto projeto) {
        return new ProjetoResponse(
            projeto.getId(),
            projeto.getTitulo(),
            projeto.getDescricao(),
            projeto.getUsuario().getId()
        );
    }
}