package com.taskflow.api.dto;

import com.taskflow.api.model.Usuario;

public record UsuarioResponse(
    Long id,
    String nome,
    String email
) {
    public static UsuarioResponse fromUsuario(Usuario usuario) {
        return new UsuarioResponse(
            usuario.getId(),
            usuario.getNome(),
            usuario.getEmail()
        );
    }
}