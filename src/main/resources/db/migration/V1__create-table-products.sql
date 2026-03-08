create table products(

    id BIGINT GENERATED ALWAYS AS IDENTITY,
    nome varchar(50) not null,
    valor DECIMAL(10,2) not null,
    quantidade_estoque INTEGER not null,
    descricao varchar(255) not null,

    primary key(id)
    );