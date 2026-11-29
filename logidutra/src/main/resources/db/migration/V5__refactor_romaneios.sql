create table entregas(
    id SERIAL primary key not null,
    cliente_id BIGINT not null,
    romaneio_id BIGINT not null,

    foreign key (romaneio_id) references romaneios(id)
);

create table entregas_produtos(
    entrega_id BIGINT not null,
    produto_id BIGINT not null,

    foreign key (entrega_id) references entregas(id),
    foreign key (produto_id) references produto(id)
);