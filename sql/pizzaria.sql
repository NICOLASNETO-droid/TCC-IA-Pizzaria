CREATE DATABASE PizzariaDB;
GO
USE PizzariaDB;
GO

CREATE TABLE Usuario (
    Id BIGINT IDENTITY(1,1) PRIMARY KEY,
    Nome NVARCHAR(100) NOT NULL,
    Email NVARCHAR(120) NOT NULL UNIQUE,
    Senha NVARCHAR(255) NOT NULL,
    Perfil NVARCHAR(30) NOT NULL
);

CREATE TABLE Produto (
    Id BIGINT IDENTITY(1,1) PRIMARY KEY,
    Nome NVARCHAR(100) NOT NULL,
    Preco DECIMAL(10,2) NOT NULL,
    Descricao NVARCHAR(255),
    Ativo BIT NOT NULL
);

CREATE TABLE Pedido (
    Id BIGINT IDENTITY(1,1) PRIMARY KEY,
    DataCriacao DATETIME2 NOT NULL,
    Status NVARCHAR(30) NOT NULL,
    Total DECIMAL(10,2) NOT NULL,
    UsuarioId BIGINT NOT NULL,
    CONSTRAINT FK_Pedido_Usuario FOREIGN KEY (UsuarioId) REFERENCES Usuario(Id)
);

CREATE TABLE ItemPedido (
    Id BIGINT IDENTITY(1,1) PRIMARY KEY,
    Quantidade INT NOT NULL,
    Subtotal DECIMAL(10,2) NOT NULL,
    PedidoId BIGINT NOT NULL,
    ProdutoId BIGINT NOT NULL,
    CONSTRAINT FK_ItemPedido_Pedido FOREIGN KEY (PedidoId) REFERENCES Pedido(Id),
    CONSTRAINT FK_ItemPedido_Produto FOREIGN KEY (ProdutoId) REFERENCES Produto(Id)
);

INSERT INTO Usuario (Nome, Email, Senha, Perfil)
VALUES ('Admin', 'admin@pizzaria.com', '$2a$10$hashbcryptaqui', 'ADMIN');

INSERT INTO Produto (Nome, Preco, Descricao, Ativo)
VALUES
('Pizza Calabresa', 45.90, 'Calabresa, queijo e cebola', 1),
('Pizza Mussarela', 39.90, 'Molho, queijo e orégano', 1);

