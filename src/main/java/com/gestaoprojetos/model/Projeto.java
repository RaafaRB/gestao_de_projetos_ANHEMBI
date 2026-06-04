package com.gestaoprojetos.model;

import com.gestaoprojetos.enums.Perfil;
import com.gestaoprojetos.enums.StatusProjeto;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "projetos")
@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
@ToString(exclude = "equipes")
public class Projeto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(columnDefinition = "TEXT")
    private String descricao;

    @Column(name = "data_inicio", nullable = false)
    private LocalDate dataInicio;

    @Column(name = "data_termino_prevista", nullable = false)
    private LocalDate dataTerminoPrevista;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusProjeto status;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "gerente_id", nullable = false)
    private Usuario gerenteResponsavel;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "alocacoes_projeto_equipe",
        joinColumns = @JoinColumn(name = "projeto_id"),
        inverseJoinColumns = @JoinColumn(name = "equipe_id")
    )
    private List<Equipe> equipes = new ArrayList<>();

    public void setGerenteResponsavel(Usuario gerenteResponsavel) {
        if (gerenteResponsavel != null && gerenteResponsavel.getPerfil() != Perfil.GERENTE && gerenteResponsavel.getPerfil() != Perfil.ADMINISTRADOR) {
            throw new IllegalArgumentException("O gerente responsável deve ter o perfil de Gerente ou Administrador.");
        }
        this.gerenteResponsavel = gerenteResponsavel;
    }

    public void adicionarEquipe(Equipe equipe) {
        if (!this.equipes.contains(equipe)) {
            this.equipes.add(equipe);
            equipe.getProjetos().add(this);
        }
    }

    public void removerEquipe(Equipe equipe) {
        if (this.equipes.contains(equipe)) {
            this.equipes.remove(equipe);
            equipe.getProjetos().remove(this);
        }
    }
}