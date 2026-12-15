CREATE TABLE equipamentos (
    id                       BIGSERIAL    PRIMARY KEY,
    patrimonio               VARCHAR(100) NOT NULL,
    nome                     VARCHAR(100) NOT NULL,
    descricao                VARCHAR(255) NOT NULL,
    categoria_id             BIGINT       NOT NULL,

    -- a "ligação" com a tabela equipamentos (chave estrangeira)
                          CONSTRAINT fk_equipamentos_categoria FOREIGN KEY (equipamento_id) REFERENCES categoria (id),

    -- só aceita os 3 status do enunciado
                          CONSTRAINT ck_equipamentos_status CHECK (status IN ('DISPONIVEL', 'EM_USO', 'MANUTENCAO'))
);