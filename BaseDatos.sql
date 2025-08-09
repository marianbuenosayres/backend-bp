create table cliente (
	edad integer, 
	estado boolean, 
	persona_id bigint not null, 
	contrasena varchar(255), 
	direccion varchar(255), 
	genero varchar(255), 
	identificacion varchar(255), 
	nombre varchar(255), 
	telefono varchar(255), 
	primary key (persona_id)
);

create table cuenta (
	estado boolean, 
	saldo_inicial numeric(16,2), 
	cliente_id bigint, 
	cuenta_id bigint not null, 
	numero_cuenta varchar(255) unique, 
	tipo_cuenta varchar(255), 
	primary key (cuenta_id)
);

create table movimiento (
	saldo numeric(16,2), 
	valor numeric(16,2), 
	cuenta_id bigint not null, 
	fecha timestamp(6),
       	movimiento_id bigint not null, 
	numero_cuenta varchar(255), 
	tipo_movimiento varchar(255), 
	primary key (movimiento_id)
);

alter table if exists movimiento add constraint FK4ea11fe7p3xa1kwwmdgi9f2fi foreign key (cuenta_id) references cuenta;
