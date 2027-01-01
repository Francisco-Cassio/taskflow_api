package com.taskflow.api.dto;

import java.time.LocalDate;

import com.taskflow.api.model.PrioridadeTarefa;
import com.taskflow.api.model.StatusTarefa;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record TarefaRequest(
    @NotBlank @Size(max = 150) String titulo,
    @NotNull StatusTarefa status,
    @NotNull PrioridadeTarefa prioridade,
    LocalDate dataLimite,
    @NotNull Long projetoId
) {}
