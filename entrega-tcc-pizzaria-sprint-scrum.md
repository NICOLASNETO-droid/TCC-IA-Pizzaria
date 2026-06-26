# TCC Pizzaria Full Stack por Sprint Scrum

## 1. Visão geral do sistema

### Conceito
Um sistema full stack divide o trabalho em camadas: o navegador mostra a interface, o backend processa as regras e o banco guarda os dados.

### Explicação curta
O aluno acessa o frontend React, faz login, vê o cardápio, monta o pedido e envia a confirmação. O frontend conversa com o backend por API REST. O backend valida dados, aplica regras de negócio e grava no SQL Server.

### Exemplo no projeto da pizzaria
- Frontend: tela de login, cardápio e pedido
- Backend: autenticação, produtos, pedidos e itens do pedido
- Banco: usuários, produtos, pedidos e relacionamento entre itens

### Erro comum
Tentar ligar o frontend direto ao banco.

### Como corrigir
Sempre fazer o frontend falar com o backend, e o backend falar com o banco.

## 2. Sprint Scrum sugerida

### Sprint 1 - Base do projeto
Objetivo: estruturar frontend, backend e banco.

Entrega:
- projeto React com páginas base
- projeto Spring Boot com estrutura inicial
- script SQL inicial

### Sprint 2 - Autenticação e menu
Objetivo: permitir login e listar produtos.

Entrega:
- tela de login funcional
- API de autenticação
- listagem de produtos no menu

### Sprint 3 - Pedido
Objetivo: montar e confirmar pedidos.

Entrega:
- carrinho/pedido no frontend
- endpoint para criar pedido
- gravação de itens no banco

### Sprint 4 - Finalização e testes
Objetivo: estabilizar a solução.

Entrega:
- correção de CORS
- tratamento de erros
- checklist final e documentação

## 3. Preparação do ambiente

### Conceito
Ambiente de desenvolvimento é o conjunto de ferramentas usadas para criar e testar o sistema.

### Explicação curta
Os alunos precisam de Node.js, npm, VS Code, Java JDK, Spring Boot e SQL Server.

### Exemplo no projeto da pizzaria
- Node.js para criar o frontend
- Java 17 ou 21 para o backend
- SQL Server para persistência

### Erro comum
Versões incompatíveis entre Java, Spring Boot e driver do banco.

### Como corrigir
Usar Java 17 ou 21 e Spring Boot 3.x com driver atualizado do SQL Server.

## 4. Estrutura final de pastas

### Frontend
```text
frontend/
  src/
    assets/
    components/
    pages/
      LoginPage.jsx
      MenuPage.jsx
      PedidoPage.jsx
    services/
      api.js
      authService.js
    App.jsx
    main.jsx
```

### Backend
```text
backend/
  src/main/java/com/pizzaria/
    controller/
    dto/
    entity/
    exception/
    repository/
    service/
    security/
  src/main/resources/
    application.properties
```

## 5. Frontend React + Vite

### 5.1 Criação do projeto

### Conceito
Vite cria uma aplicação React rápida para desenvolvimento.

### Explicação curta
Ele fornece o esqueleto inicial do frontend com hot reload.

### Exemplo no projeto da pizzaria
```bash
npm create vite@latest frontend -- --template react
cd frontend
npm install
```

### Erro comum
Esquecer de instalar dependências após criar o projeto.

### Como corrigir
Executar `npm install` dentro da pasta do frontend.

### 5.2 Instalação de bibliotecas
```bash
npm install axios react-router-dom react-hook-form bootstrap react-bootstrap
```

### 5.3 `main.jsx`

**Arquivo:** `frontend/src/main.jsx`  
**Objetivo:** inicializar a aplicação, carregar o Bootstrap e renderizar o `App`.

```jsx
import React from "react";
import ReactDOM from "react-dom/client";
import App from "./App";
import "bootstrap/dist/css/bootstrap.min.css";

ReactDOM.createRoot(document.getElementById("root")).render(
  <React.StrictMode>
    <App />
  </React.StrictMode>
);
```

### Como testar
Abrir o frontend e confirmar que os estilos do Bootstrap aparecem.

### 5.4 `App.jsx`

**Arquivo:** `frontend/src/App.jsx`  
**Objetivo:** organizar as rotas da aplicação.

```jsx
import { BrowserRouter, Routes, Route, Navigate } from "react-router-dom";
import LoginPage from "./pages/LoginPage";
import MenuPage from "./pages/MenuPage";
import PedidoPage from "./pages/PedidoPage";

export default function App() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/" element={<LoginPage />} />
        <Route path="/menu" element={<MenuPage />} />
        <Route path="/pedido" element={<PedidoPage />} />
        <Route path="*" element={<Navigate to="/" replace />} />
      </Routes>
    </BrowserRouter>
  );
}
```

### Como testar
Trocar a URL manualmente para `/menu` e `/pedido`.

### 5.5 `api.js`

**Arquivo:** `frontend/src/services/api.js`  
**Objetivo:** centralizar as chamadas HTTP para o backend.

```jsx
import axios from "axios";

const api = axios.create({
  baseURL: "http://localhost:8080/api",
});

export default api;
```

### 5.6 `authService.js`

**Arquivo:** `frontend/src/services/authService.js`  
**Objetivo:** concentrar a regra de login.

```jsx
import api from "./api";

export async function login(email, senha) {
  const response = await api.post("/auth/login", { email, senha });
  return response.data;
}
```

### 5.7 Páginas base

**Arquivo:** `frontend/src/pages/LoginPage.jsx`  
**Objetivo:** autenticar o usuário.

```jsx
import { useForm } from "react-hook-form";
import { useNavigate } from "react-router-dom";
import { login } from "../services/authService";

export default function LoginPage() {
  const { register, handleSubmit } = useForm();
  const navigate = useNavigate();

  const onSubmit = async (data) => {
    await login(data.email, data.senha);
    navigate("/menu");
  };

  return (
    <div className="container py-5">
      <h1 className="mb-4">Login</h1>
      <form onSubmit={handleSubmit(onSubmit)} className="col-md-4">
        <input className="form-control mb-3" placeholder="Email" {...register("email")} />
        <input className="form-control mb-3" type="password" placeholder="Senha" {...register("senha")} />
        <button className="btn btn-primary">Entrar</button>
      </form>
    </div>
  );
}
```

**Arquivo:** `frontend/src/pages/MenuPage.jsx`  
**Objetivo:** listar produtos.

```jsx
export default function MenuPage() {
  return (
    <div className="container py-5">
      <h1>Cardápio</h1>
      <p>Aqui serão exibidos os produtos da pizzaria.</p>
    </div>
  );
}
```

**Arquivo:** `frontend/src/pages/PedidoPage.jsx`  
**Objetivo:** mostrar o pedido do cliente.

```jsx
export default function PedidoPage() {
  return (
    <div className="container py-5">
      <h1>Pedido</h1>
      <p>Aqui o aluno organiza itens, total e confirmação.</p>
    </div>
  );
}
```

## 6. Backend Spring Boot

### 6.1 Criação do projeto

### Conceito
Spring Boot acelera a criação de APIs em Java.

### Explicação curta
Ele entrega estrutura pronta para controller, service, repository e integração com banco.

### Exemplo no projeto da pizzaria
Gerar projeto com:
- Spring Web
- Spring Data JPA
- Spring Security
- Validation
- Lombok
- SQL Server Driver

### Erro comum
Esquecer de incluir o driver do banco no projeto.

### Como corrigir
Adicionar a dependência do SQL Server no `pom.xml`.

### 6.2 `application.properties`

**Arquivo:** `backend/src/main/resources/application.properties`  
**Objetivo:** configurar banco, porta e JPA.

```properties
server.port=8080

spring.datasource.url=jdbc:sqlserver://localhost:1433;databaseName=PizzariaDB;encrypt=true;trustServerCertificate=true
spring.datasource.username=sa
spring.datasource.password=SuaSenhaForteAqui
spring.datasource.driver-class-name=com.microsoft.sqlserver.jdbc.SQLServerDriver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.SQLServerDialect
```

### Como testar
Subir a API e observar se conecta ao banco sem erro.

### 6.3 Entidades

**Arquivo:** `backend/src/main/java/com/pizzaria/entity/Usuario.java`  
**Objetivo:** representar usuários.

```java
package com.pizzaria.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String email;
    private String senha;
    private String perfil;
}
```

**Arquivo:** `backend/src/main/java/com/pizzaria/entity/Produto.java`  
**Objetivo:** representar produtos do cardápio.

```java
package com.pizzaria.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
public class Produto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private BigDecimal preco;
    private String descricao;
    private Boolean ativo;
}
```

**Arquivo:** `backend/src/main/java/com/pizzaria/entity/Pedido.java`  
**Objetivo:** representar pedidos.

```java
package com.pizzaria.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Entity
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime dataCriacao;
    private String status;

    @ManyToOne
    private Usuario usuario;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL)
    private List<ItemPedido> itens;
}
```

**Arquivo:** `backend/src/main/java/com/pizzaria/entity/ItemPedido.java`  
**Objetivo:** ligar pedido e produto.

```java
package com.pizzaria.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
public class ItemPedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Integer quantidade;
    private BigDecimal subtotal;

    @ManyToOne
    private Pedido pedido;

    @ManyToOne
    private Produto produto;
}
```

### 6.4 DTOs

### Conceito
DTO é um objeto de transferência usado para não expor a entidade diretamente.

### Explicação curta
Ele recebe e envia apenas os dados necessários.

### Exemplo no projeto da pizzaria
Usar `LoginDTO`, `PedidoDTO` e `ItemPedidoDTO`.

### Erro comum
Retornar entidade JPA diretamente para o frontend.

### Como corrigir
Criar DTOs para entrada e saída.

### 6.5 Repositories

**Arquivo:** `backend/src/main/java/com/pizzaria/repository/UsuarioRepository.java`

```java
package com.pizzaria.repository;

import com.pizzaria.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByEmail(String email);
}
```

### 6.6 Services

**Arquivo:** `backend/src/main/java/com/pizzaria/service/AuthService.java`

```java
package com.pizzaria.service;

import com.pizzaria.entity.Usuario;
import com.pizzaria.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AuthService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario login(String email, String senha) {
        return usuarioRepository.findByEmail(email)
                .filter(usuario -> passwordEncoder.matches(senha, usuario.getSenha()))
                .orElseThrow(() -> new RuntimeException("Credenciais inválidas"));
    }
}
```

### 6.7 Controllers

**Arquivo:** `backend/src/main/java/com/pizzaria/controller/AuthController.java`

```java
package com.pizzaria.controller;

import com.pizzaria.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        authService.login(request.email(), request.senha());
        return "OK";
    }

    public record LoginRequest(String email, String senha) {}
}
```

### 6.8 CORS

### Conceito
CORS controla quais origens podem chamar a API.

### Explicação curta
Sem CORS, o navegador pode bloquear a comunicação entre frontend e backend.

### Exemplo no projeto da pizzaria
Permitir `http://localhost:5173`.

### Erro comum
Liberar CORS no controller e esquecer o restante da aplicação.

### Como corrigir
Usar configuração global quando o projeto crescer.

### 6.9 Segurança e senha

### Conceito
BCrypt protege senhas com hash forte.

### Explicação curta
A senha não deve ficar salva em texto puro.

### Exemplo no projeto da pizzaria
Salvar o hash gerado pelo BCrypt no cadastro do usuário.

### Erro comum
Comparar senha digitada com senha em texto puro no banco.

### Como corrigir
Comparar com `BCryptPasswordEncoder`.

## 7. Banco SQL Server

### 7.1 Criação do banco

```sql
CREATE DATABASE PizzariaDB;
GO
USE PizzariaDB;
GO
```

### 7.2 Tabelas

```sql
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
```

### 7.3 Dados de exemplo

```sql
INSERT INTO Usuario (Nome, Email, Senha, Perfil)
VALUES ('Admin', 'admin@pizzaria.com', '$2a$10$hashbcryptaqui', 'ADMIN');

INSERT INTO Produto (Nome, Preco, Descricao, Ativo)
VALUES
('Pizza Calabresa', 45.90, 'Calabresa, queijo e cebola', 1),
('Pizza Mussarela', 39.90, 'Queijo mussarela e molho', 1);
```

### 7.4 Relacionamentos
- `Usuario` 1 para N `Pedido`
- `Pedido` 1 para N `ItemPedido`
- `Produto` 1 para N `ItemPedido`

## 8. Integração e testes

### 8.1 Testar backend isolado
1. subir o Spring Boot
2. chamar a API pelo Postman ou Insomnia
3. validar resposta e status HTTP

### 8.2 Testar frontend isolado
1. subir o Vite
2. abrir o navegador
3. verificar navegação entre rotas

### 8.3 Testar fluxo completo
1. fazer login
2. carregar produtos
3. montar pedido
4. confirmar pedido
5. verificar persistência no banco

### 8.4 Erros comuns
- porta 8080 ocupada
- porta 5173 ocupada
- CORS bloqueando chamadas
- URL do banco incorreta
- senha do SQL Server errada

## 9. Checklist final de entrega

- banco criado
- tabelas criadas
- backend subindo sem erro
- frontend subindo sem erro
- login funcionando
- menu carregando produtos
- pedido calculando total
- integração com API funcionando
- tratamento de erros implementado
- documentação organizada

## 10. Sugestões de melhoria para apresentação do TCC

1. adicionar histórico de pedidos por usuário
2. colocar tela de administração de produtos
3. mostrar status do pedido em tempo real
4. incluir validações mais completas no formulário
5. registrar logs de erro no backend

## 11. Lista de erros comuns e soluções

- **Erro:** frontend sem estilos
  **Solução:** importar o Bootstrap no `main.jsx`

- **Erro:** rota não abre
  **Solução:** revisar `react-router-dom` e o `BrowserRouter`

- **Erro:** login falha sempre
  **Solução:** conferir payload, endpoint e comparação de senha

- **Erro:** banco não conecta
  **Solução:** revisar URL, usuário, senha e driver JDBC

- **Erro:** CORS bloqueia
  **Solução:** liberar a origem do frontend no backend

## 12. Encerramento didático

O projeto da pizzaria fica mais fácil de explicar quando o aluno pensa assim: o frontend coleta dados, o backend valida e processa, e o banco guarda tudo com relacionamento correto. Em apresentação de TCC, a melhor defesa é mostrar o fluxo completo funcionando, mesmo com interface simples.
