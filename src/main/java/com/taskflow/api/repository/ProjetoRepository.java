package com.taskflow.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.taskflow.api.model.Projeto;
import java.util.List;

public interface ProjetoRepository extends JpaRepository<Projeto, Long> {
    List<Projeto> findByUsuarioId(Long usuarioId);
}
