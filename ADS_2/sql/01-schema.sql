CREATE TABLE IF NOT EXISTS Categoria (
    idCategoria BIGSERIAL PRIMARY KEY,
    nome VARCHAR(120) NOT NULL UNIQUE,
    descricao TEXT NOT NULL
    );

CREATE TABLE IF NOT EXISTS Sindico (
    idSindico BIGSERIAL PRIMARY KEY,
    nome VARCHAR(160) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    telefone VARCHAR(20) NOT NULL UNIQUE,
    cpf VARCHAR(14) NOT NULL UNIQUE,
    senha TEXT NOT NULL,
    dataCadastro TIMESTAMP NOT NULL
    );

CREATE TABLE IF NOT EXISTS Morador (
    idMorador BIGSERIAL PRIMARY KEY,
    nome VARCHAR(160) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    telefone VARCHAR(20) NOT NULL UNIQUE,
    bloco VARCHAR(40) NOT NULL,
    unidade VARCHAR(40) NOT NULL,
    ativo BOOLEAN NOT NULL DEFAULT TRUE
    );

CREATE TABLE IF NOT EXISTS Prestador (
    idPrestador BIGSERIAL PRIMARY KEY,
    nome VARCHAR(160) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    telefone VARCHAR(20) NOT NULL UNIQUE,
    idCategoria BIGINT NOT NULL,
    descricao TEXT NOT NULL,
    ativo BOOLEAN NOT NULL DEFAULT TRUE,
    CONSTRAINT fk_prestador_categoria
    FOREIGN KEY (idCategoria) REFERENCES Categoria(idCategoria)
    );

CREATE TABLE IF NOT EXISTS Indicacao (
    idIndicacao BIGSERIAL PRIMARY KEY,
    idMorador BIGINT NOT NULL,
    idPrestador BIGINT NOT NULL,
    idCategoria BIGINT NOT NULL,
    dataIndicacao TIMESTAMP NOT NULL,
    CONSTRAINT fk_indicacao_morador
    FOREIGN KEY (idMorador) REFERENCES Morador(idMorador),
    CONSTRAINT fk_indicacao_prestador
    FOREIGN KEY (idPrestador) REFERENCES Prestador(idPrestador),
    CONSTRAINT fk_indicacao_categoria
    FOREIGN KEY (idCategoria) REFERENCES Categoria(idCategoria),
    CONSTRAINT uq_indicacao UNIQUE (idMorador, idPrestador, idCategoria)
    );

CREATE INDEX IF NOT EXISTS idx_morador_nome ON Morador(nome);
CREATE INDEX IF NOT EXISTS idx_prestador_nome ON Prestador(nome);
CREATE INDEX IF NOT EXISTS idx_indicacao_data ON Indicacao(dataIndicacao DESC);