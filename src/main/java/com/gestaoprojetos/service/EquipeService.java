package com.gestaoprojetos.service;

import com.gestaoprojetos.model.Equipe;
import com.gestaoprojetos.model.Usuario;
import com.gestaoprojetos.repository.EquipeRepository;
import com.gestaoprojetos.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class EquipeService {

    private final EquipeRepository equipeRepository;
    private final UsuarioRepository usuarioRepository;

    @Autowired
    public EquipeService(EquipeRepository equipeRepository, UsuarioRepository usuarioRepository) {
        this.equipeRepository = equipeRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public List<Equipe> listarTodos() {
        return equipeRepository.findAll();
    }

    public Equipe buscarPorId(Long id) {
        return equipeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Equipe não encontrada com ID: " + id));
    }

    public Equipe salvar(Equipe equipe) {
        if (equipe.getId() == null) {
            if (equipeRepository.findByNome(equipe.getNome()).isPresent()) {
                throw new IllegalArgumentException("Já existe uma equipe cadastrada com o nome: " + equipe.getNome());
            }
        }
        return equipeRepository.save(equipe);
    }

    public void deletar(Long id) {
        Equipe equipe = buscarPorId(id);
        equipeRepository.delete(equipe);
    }

    public void adicionarMembro(Long equipeId, Long usuarioId) {
        Equipe equipe = buscarPorId(equipeId);
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado com ID: " + usuarioId));

        equipe.adicionarMembro(usuario);
        equipeRepository.save(equipe);
    }

    public void removerMembro(Long equipeId, Long usuarioId) {
        Equipe equipe = buscarPorId(equipeId);
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado com ID: " + usuarioId));

        equipe.removerMembro(usuario);
        equipeRepository.save(equipe);
    }
}