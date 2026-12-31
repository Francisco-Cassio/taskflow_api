package com.taskflow.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ProjetoRequest(
    @NotBlank @Size(max = 120) String titulo,
    String descricao,
    @NotNull Long usuarioId
) {}