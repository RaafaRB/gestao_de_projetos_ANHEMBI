package com.gestaoprojetos.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "equipes")
@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
@ToString(exclude = {"membros", "projetos"})
public class Equipe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(columnDefinition = "TEXT")
    private String descricao;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "equipe_membros",
        joinColumns = @JoinColumn(name = "equipe_id"),
        inverseJoinColumns = @JoinColumn(name = "usuario_id")
    )
    private List<Usuario> membros = new ArrayList<>();

    @ManyToMany(mappedBy = "equipes", fetch = FetchType.LAZY)
    private List<Projeto> projetos = new ArrayList<>();

    public void adicionarMembro(Usuario usuario) {
        if (!this.membros.contains(usuario)) {
            this.membros.add(usuario);
        }
    }

    public void removerMembro(Usuario usuario) {
        this.membros.remove(usuario);
    }
}