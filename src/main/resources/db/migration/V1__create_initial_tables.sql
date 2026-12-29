create table usuario (
	id bigserial primary key,
	nome varchar(100) not null,
	email varchar(150) not null unique,
	senha varchar(255) not null
);

create table projeto (
	id bigserial primary key ,
	titulo varchar(120) not null,
	descricao text,
	usuarioId  bigint not null references usuario(id)
);

create table tarefa (
	id bigserial primary key,
	titulo varchar(150) not null,
	status varchar(30) not null check (status in ('A_FAZER', 'EM_ANDAMENTO', 'CONCLUIDA')),
	prioridade varchar(20) not null check (prioridade in ('BAIXA', 'MEDIA', 'ALTA')),
	dataLimite date,
	projetoId bigint not null references projeto(id)
);

create index idx_projeto_usuarioId on projeto(usuarioId);

create index idx_tarefa_projetoId on tarefa(projetoId);