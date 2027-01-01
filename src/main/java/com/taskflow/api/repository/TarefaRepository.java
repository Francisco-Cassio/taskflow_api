package com.taskflow.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.taskflow.api.model.Tarefa;
import java.util.List;


public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
    List<Tarefa> findByProjetoId(Long projetoId);
}
