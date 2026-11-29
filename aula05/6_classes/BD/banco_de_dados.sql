DROP DATABASE IF EXISTS bd_atv_final;

CREATE DATABASE bd_atv_final DEFAULT CHARACTER SET utf8mb4;
USE bd_atv_final;

CREATE USER IF NOT EXISTS 'a.n4tasha'@'localhost' IDENTIFIED BY 'strawberry';
GRANT SELECT, INSERT, DELETE, UPDATE ON bd_atv_final.* TO 'a.n4tasha'@'localhost';
FLUSH PRIVILEGES;

CREATE table bicicleta (
	bic_id bigint not null auto_increment,
	bic_cor VARCHAR(100) NOT NULL,
    bic_modelo VARCHAR(100) NOT NULL,
    bic_marca VARCHAR(100) NOT NULL,
    
    PRIMARY KEY (bic_id)
    
);

create table cabelo (
	cab_id bigint not null auto_increment,
	cab_cor VARCHAR(100) NOT NULL,
    cab_tamanho double NOT NULL,
    cab_textura VARCHAR(100) NOT NULL,
    
    PRIMARY KEY (cab_id)
);

create table colecao (
	col_id bigint not null auto_increment,
	col_tipo VARCHAR(100) NOT NULL,
    col_quantidade bigint NOT NULL,
    col_valor double NOT NULL,
    
    PRIMARY KEY (col_id)
);

create table desenho (
	des_id bigint not null auto_increment,
	des_cor VARCHAR(100) NOT NULL,
    des_estilo VARCHAR(100) NOT NULL,
    des_autor VARCHAR(100) NOT NULL,
    
    PRIMARY KEY (des_id)
);

create table mascara (
	mas_id bigint not null auto_increment,
	mas_material VARCHAR(100) NOT NULL,
    mas_estampa VARCHAR(100) NOT NULL,
    mas_estilo VARCHAR(100) NOT NULL,
    
    PRIMARY KEY (mas_id)
);

create table rosto (
	ros_id bigint not null auto_increment,
	ros_olho VARCHAR(100) NOT NULL,
    ros_nariz VARCHAR(100) NOT NULL,
    ros_boca VARCHAR(100) NOT NULL,
    
    PRIMARY KEY (ros_id)
);
