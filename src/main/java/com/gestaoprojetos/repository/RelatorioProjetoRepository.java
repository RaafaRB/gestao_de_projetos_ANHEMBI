package com.gestaoprojetos.repository;

import com.gestaoprojetos.model.RelatorioProjeto;
import com.gestaoprojetos.model.Projeto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RelatorioProjetoRepository extends JpaRepository<RelatorioProjeto, Long> {
    List<RelatorioProjeto> findByProjeto(Projeto projeto);
}