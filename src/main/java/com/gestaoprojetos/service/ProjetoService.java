package com.gestaoprojetos.service;

import com.gestaoprojetos.model.Projeto;
import com.gestaoprojetos.model.Equipe;
import com.gestaoprojetos.repository.ProjetoRepository;
import com.gestaoprojetos.repository.EquipeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ProjetoService {

    private final ProjetoRepository projetoRepository;
    private final EquipeRepository equipeRepository;

    @Autowired
    public ProjetoService(ProjetoRepository projetoRepository, EquipeRepository equipeRepository) {
        this.projetoRepository = projetoRepository;
        this.equipeRepository = equipeRepository;
    }

    public List<Projeto> listarTodos() {
        return projetoRepository.findAll();
    }

    public Projeto buscarPorId(Long id) {
        return projetoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Projeto não encontrado com ID: " + id));
    }

    public Projeto salvar(Projeto projeto) {
        if (projeto.getDataInicio() != null && projeto.getDataTerminoPrevista() != null) {
            if (projeto.getDataTerminoPrevista().isBefore(projeto.getDataInicio())) {
                throw new IllegalArgumentException("A data de término prevista não pode ser anterior à data de início.");
            }
        }
        return projetoRepository.save(projeto);
    }

    public void deletar(Long id) {
        Projeto projeto = buscarPorId(id);
        projetoRepository.delete(projeto);
    }

    public void alocarEquipe(Long projetoId, Long equipeId) {
        Projeto projeto = buscarPorId(projetoId);
        Equipe equipe = equipeRepository.findById(equipeId)
                .orElseThrow(() -> new IllegalArgumentException("Equipe não encontrada com ID: " + equipeId));

        projeto.adicionarEquipe(equipe);
        projetoRepository.save(projeto);
    }

    public void desalocarEquipe(Long projetoId, Long equipeId) {
        Projeto projeto = buscarPorId(projetoId);
        Equipe equipe = equipeRepository.findById(equipeId)
                .orElseThrow(() -> new IllegalArgumentException("Equipe não encontrada com ID: " + equipeId));

        projeto.removerEquipe(equipe);
        projetoRepository.save(projeto);
    }
}