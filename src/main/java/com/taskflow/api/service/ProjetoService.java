package com.taskflow.api.service;

import org.springframework.stereotype.Service;

import com.taskflow.api.dto.ProjetoRequest;
import com.taskflow.api.dto.ProjetoResponse;
import com.taskflow.api.exception.RecursoNaoEncontradoException;
import com.taskflow.api.model.Projeto;
import com.taskflow.api.repository.ProjetoRepository;
import com.taskflow.api.repository.UsuarioRepository;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProjetoService {
    private final ProjetoRepository projetoRepository;
    private final UsuarioRepository usuarioRepository;

    public ProjetoService(ProjetoRepository projetoRepository, UsuarioRepository usuarioRepository) {
        this.projetoRepository = projetoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional public ProjetoResponse criar(ProjetoRequest request) {
        var usuario = usuarioRepository.findById(request.usuarioId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado"));

        var projeto = new Projeto(request.titulo(), request.descricao(), usuario);
        Projeto salvo = projetoRepository.save(projeto);
        return ProjetoResponse.fromProjeto(salvo);
    }

    @Transactional(readOnly = true)
    public List<ProjetoResponse> listar(Long usuarioId) {
        List<Projeto> projetos;
        if (usuarioId != null) {
            projetos = projetoRepository.findByUsuarioId(usuarioId);
        } else {
            projetos = projetoRepository.findAll();
        }

        return projetos.stream()
                .map(ProjetoResponse::fromProjeto)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProjetoResponse buscaPorId(Long id) {
        Projeto projeto = projetoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Projeto não encontrado"));
        return ProjetoResponse.fromProjeto(projeto);
    }

    @Transactional public ProjetoResponse atualizar(Long id, ProjetoRequest request) {
        var projeto = projetoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Projeto não encontrado"));

        projeto.setTitulo(request.titulo());
        projeto.setDescricao(request.descricao());
        Projeto salvo = projetoRepository.save(projeto);
        return ProjetoResponse.fromProjeto(salvo);
    }

    @Transactional
    public void deletar(Long id) {
        Projeto projeto = projetoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Projeto não encontrado"));
        projetoRepository.delete(projeto);
    }
}
