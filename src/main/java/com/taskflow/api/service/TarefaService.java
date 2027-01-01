package com.taskflow.api.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.taskflow.api.dto.TarefaRequest;
import com.taskflow.api.dto.TarefaResponse;
import com.taskflow.api.exception.RecursoNaoEncontradoException;
import com.taskflow.api.model.StatusTarefa;
import com.taskflow.api.model.Tarefa;
import com.taskflow.api.repository.ProjetoRepository;
import com.taskflow.api.repository.TarefaRepository;

import org.springframework.transaction.annotation.Transactional;

@Service
public class TarefaService {
    private final TarefaRepository tarefaRepository;
    private final ProjetoRepository projetoRepository;

    public TarefaService(TarefaRepository tarefaRepository, ProjetoRepository projetoRepository) {
        this.tarefaRepository = tarefaRepository;
        this.projetoRepository = projetoRepository;
    }

    @Transactional public TarefaResponse criar(TarefaRequest request) {
        var projeto = projetoRepository.findById(request.projetoId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Projeto não encontrado"));

        var tarefa = new Tarefa(
                request.titulo(),
                request.dataLimite(),
                request.status(),
                request.prioridade(),
                projeto
        );

        Tarefa salva = tarefaRepository.save(tarefa);
        return TarefaResponse.fromTarefa(salva);
    }

    @Transactional(readOnly = true)
    public List<TarefaResponse> listar(Long projetoId, StatusTarefa status) {
        List<Tarefa> tarefas;
        if (projetoId != null) {
            tarefas = tarefaRepository.findByProjetoId(projetoId);
        } else {
            tarefas = tarefaRepository.findAll();
        }

        return tarefas.stream()
                .filter(t -> status == null || t.getStatus() == status)
                .map(TarefaResponse::fromTarefa)
                .toList();
    }

    @Transactional(readOnly = true)
    public TarefaResponse buscarPorId(Long id) {
        Tarefa tarefa = tarefaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Tarefa não encontrada"));
        return TarefaResponse.fromTarefa(tarefa);
    }

    @Transactional public TarefaResponse atualizar(Long id, TarefaRequest request) {
        var tarefa = tarefaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Tarefa não encontrada"));

        tarefa.setTitulo(request.titulo());
        tarefa.setStatus(request.status());
        tarefa.setPrioridade(request.prioridade());
        tarefa.setDataLimite(request.dataLimite());

        Tarefa salva = tarefaRepository.save(tarefa);
        return TarefaResponse.fromTarefa(salva);
    }

    @Transactional
    public void deletar(Long id) {
        Tarefa tarefa = tarefaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Tarefa não encontrada"));
        tarefaRepository.delete(tarefa);
    }
}
