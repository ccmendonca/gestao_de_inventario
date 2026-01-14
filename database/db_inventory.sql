
/**
 * Author:  {claudiomendonca}
 */

DROP DATABASE IF EXISTS gestaodeinventario;

CREATE TABLE estadoconservacao (
  codigo int NOT NULL AUTO_INCREMENT,
  descricao_estado varchar(50) NOT NULL,
  PRIMARY KEY (codigo));

INSERT INTO `estadoconservacao` VALUES (1,'Bom'),(2,'Mal');

CREATE TABLE item (
  codigo int NOT NULL AUTO_INCREMENT,
  descricao_item varchar(100) NOT NULL,
  quantidade int NOT NULL,
  preco double NOT NULL,
  anoservico varchar(25) NOT NULL,
  codigounidade int NOT NULL,
  codigoestado int NOT NULL,
  codigosector int NOT NULL,
  PRIMARY KEY (codigo),
  KEY fk_unidademedida_item (codigounidade),
  KEY fk_estadoconservacao_item (codigoestado),
  KEY fk_sector_item (codigosector),
  CONSTRAINT fk_estadoconservacao_item FOREIGN KEY (codigoestado) REFERENCES estadoconservacao (codigo),
  CONSTRAINT fk_sector_item FOREIGN KEY (codigosector) REFERENCES sector (codigo),
  CONSTRAINT fk_unidademedida_item FOREIGN KEY (codigounidade) REFERENCES unidademedida (codigo));

INSERT INTO item VALUES (1,'Impressora',2,478000,'2',1,2,7),(2,'Computador',3,189990,'3',1,2,5);

CREATE TABLE sector (
  codigo int NOT NULL AUTO_INCREMENT,
  abreviatura varchar(25) NOT NULL,
  nome varchar(100) NOT NULL,
  PRIMARY KEY (codigo));

INSERT INTO sector VALUES (1,'Cont','Contabilidade'),(2,'Cant','Cantina'),(3,'Form','Formação'),(4,'H&L','Higiêne e Limpeza'),(5,'Pap','Papelaria'),(6,'Prd','Produção'),(7,'Secret','Secretaria');


CREATE TABLE unidademedida (
  codigo int NOT NULL AUTO_INCREMENT,
  descricao varchar(50) NOT NULL,
  PRIMARY KEY (codigo));

INSERT INTO unidademedida VALUES (1,'Caixa'),(2,'Embalagem'),(3,''),(4,'Pacote'),(5,'Resma');