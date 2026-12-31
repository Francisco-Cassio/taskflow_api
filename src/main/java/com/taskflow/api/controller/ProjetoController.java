package com.taskflow.api.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import com.taskflow.api.dto.ProjetoRequest;
import com.taskflow.api.dto.ProjetoResponse;
import com.taskflow.api.service.ProjetoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/projetos")
public class ProjetoController {
    private final ProjetoService projetoService;

    public ProjetoController(ProjetoService projetoService) {
        this.projetoService = projetoService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProjetoResponse criar(@RequestBody @Valid ProjetoRequest request) {
        return projetoService.criar(request);
    }

    @GetMapping
    public List<ProjetoResponse> listar(@RequestParam(required = false) Long usuarioId) {
        return projetoService.listar(usuarioId);
}

    @GetMapping("/{id}")
    public ProjetoResponse buscaPorId(@PathVariable Long id) {
        return projetoService.buscaPorId(id);
    }

    @PutMapping("/{id}")
    public ProjetoResponse atualizar(@PathVariable Long id, @RequestBody @Valid ProjetoRequest request) {
        return projetoService.atualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        projetoService.deletar(id);
    }
}
