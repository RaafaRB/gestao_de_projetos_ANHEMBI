package com.gestaoprojetos.repository;

import com.gestaoprojetos.model.Tarefa;
import com.gestaoprojetos.model.Projeto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
    List<Tarefa> findByProjeto(Projeto projeto);
}