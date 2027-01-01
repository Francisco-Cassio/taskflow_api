package com.taskflow.api.service;

import org.springframework.stereotype.Service;
import com.taskflow.api.repository.UsuarioRepository;
import org.springframework.transaction.annotation.Transactional;
import com.taskflow.api.dto.CriarUsuarioRequest;
import com.taskflow.api.dto.UsuarioResponse;
import com.taskflow.api.exception.ConflitoException;
import com.taskflow.api.exception.RecursoNaoEncontradoException;
import com.taskflow.api.model.Usuario;
import java.util.List;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional public UsuarioResponse criar(CriarUsuarioRequest request) {
        if (usuarioRepository.existsByEmail(request.email())) {
            throw new ConflitoException("Email já cadastrado");
        }

        Usuario usuario = new Usuario(request.nome(), request.email(), request.senha());
        Usuario salvo = usuarioRepository.save(usuario);
        return UsuarioResponse.fromUsuario(salvo);
    }

    @Transactional(readOnly = true) public List<UsuarioResponse> listarTodos() {
        List<Usuario> usuarios = usuarioRepository.findAll();
        return usuarios.stream()
                .map(usuario -> new UsuarioResponse(usuario.getId(), usuario.getNome(), usuario.getEmail()))
                .toList();
    }

    @Transactional(readOnly = true) public UsuarioResponse buscarPorId(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado"));

        return new UsuarioResponse(usuario.getId(), usuario.getNome(), usuario.getEmail());
    }
}
