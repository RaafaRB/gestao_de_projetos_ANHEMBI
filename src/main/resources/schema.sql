CREATE TABLE IF NOT EXISTS usuarios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome_completo VARCHAR(255) NOT NULL,
    cpf VARCHAR(14) NOT NULL,
    email VARCHAR(255) NOT NULL,
    cargo VARCHAR(255) NOT NULL,
    login VARCHAR(255) NOT NULL,
    senha VARCHAR(255) NOT NULL,
    perfil VARCHAR(50) NOT NULL,
    CONSTRAINT uq_usuario_cpf UNIQUE (cpf),
    CONSTRAINT uq_usuario_email UNIQUE (email),
    CONSTRAINT uq_usuario_login UNIQUE (login)
);

CREATE TABLE IF NOT EXISTS equipes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    descricao TEXT,
    CONSTRAINT uq_equipe_nome UNIQUE (nome)
);

CREATE TABLE IF NOT EXISTS equipe_membros (
    equipe_id BIGINT NOT NULL,
    usuario_id BIGINT NOT NULL,
    PRIMARY KEY (equipe_id, usuario_id),
    CONSTRAINT fk_equipe_membros_equipe FOREIGN KEY (equipe_id) REFERENCES equipes(id) ON DELETE CASCADE,
    CONSTRAINT fk_equipe_membros_usuario FOREIGN KEY (usuario_id) REFERENCES usuarios(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS projetos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    descricao TEXT,
    data_inicio DATE NOT NULL,
    data_termino_prevista DATE NOT NULL,
    status VARCHAR(50) NOT NULL,
    gerente_id BIGINT NOT NULL,
    CONSTRAINT fk_projetos_gerente FOREIGN KEY (gerente_id) REFERENCES usuarios(id)
);

CREATE TABLE IF NOT EXISTS alocacoes_projeto_equipe (
    projeto_id BIGINT NOT NULL,
    equipe_id BIGINT NOT NULL,
    PRIMARY KEY (projeto_id, equipe_id),
    CONSTRAINT fk_alocacoes_projeto FOREIGN KEY (projeto_id) REFERENCES projetos(id) ON DELETE CASCADE,
    CONSTRAINT fk_alocacoes_equipe FOREIGN KEY (equipe_id) REFERENCES equipes(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS tarefas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    descricao TEXT,
    data_criacao DATE NOT NULL,
    data_limite DATE NOT NULL,
    status VARCHAR(50) NOT NULL,
    projeto_id BIGINT NOT NULL,
    responsavel_id BIGINT,
    CONSTRAINT fk_tarefas_projeto FOREIGN KEY (projeto_id) REFERENCES projetos(id) ON DELETE CASCADE,
    CONSTRAINT fk_tarefas_responsavel FOREIGN KEY (responsavel_id) REFERENCES usuarios(id) ON DELETE SET NULL
);

CREATE TABLE IF NOT EXISTS relatorios_projeto (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    projeto_id BIGINT NOT NULL,
    data_geracao DATE NOT NULL,
    resumo_progresso TEXT,
    CONSTRAINT fk_relatorios_projeto FOREIGN KEY (projeto_id) REFERENCES projetos(id) ON DELETE CASCADE
);