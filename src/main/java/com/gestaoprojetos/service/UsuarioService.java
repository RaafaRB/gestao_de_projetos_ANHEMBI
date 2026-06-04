package com.gestaoprojetos.service;

import com.gestaoprojetos.model.Usuario;
import com.gestaoprojetos.enums.Perfil;
import com.gestaoprojetos.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    @Autowired
    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    public List<Usuario> listarPorPerfil(Perfil perfil) {
        return usuarioRepository.findByPerfil(perfil);
    }

    public Usuario buscarPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado com ID: " + id));
    }

    public Usuario salvar(Usuario usuario) {

        if (usuario.getId() == null) {
            if (usuarioRepository.findByCpf(usuario.getCpf()).isPresent()) {
                throw new IllegalArgumentException("Já existe um usuário cadastrado com o CPF: " + usuario.getCpf());
            }
            if (usuarioRepository.findByLogin(usuario.getLogin()).isPresent()) {
                throw new IllegalArgumentException("Já existe um usuário cadastrado com o login: " + usuario.getLogin());
            }
            if (usuarioRepository.findByEmail(usuario.getEmail()).isPresent()) {
                throw new IllegalArgumentException("Já existe um usuário cadastrado com o e-mail: " + usuario.getEmail());
            }
        }
        return usuarioRepository.save(usuario);
    }

    public void deletar(Long id) {
        Usuario usuario = buscarPorId(id);
        usuarioRepository.delete(usuario);
    }
}