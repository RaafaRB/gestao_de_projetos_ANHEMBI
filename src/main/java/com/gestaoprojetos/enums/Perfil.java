package com.gestaoprojetos.enums;

public enum Perfil {
    ADMINISTRADOR("Administrador"),
    GERENTE("Gerente de Projeto"),
    COLABORADOR("Colaborador");

    private final String descricao;

    Perfil(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}