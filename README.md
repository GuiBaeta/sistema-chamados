# Sistema de Chamados Internos

Sistema web para gerenciamento de chamados internos, permitindo abertura, acompanhamento, atualização de status, filtros e distribuição de chamados entre responsáveis.

Projeto desenvolvido utilizando Java com Spring Boot seguindo uma arquitetura em camadas.

---

# Tecnologias utilizadas

## Backend

- Java 21
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate
- Maven

## Banco de dados

- H2 Database

O banco H2 foi escolhido por ser simples para execução local e testes, não exigindo instalação adicional.

## Frontend

- Thymeleaf
- HTML5
- CSS3
- JavaScript

---

# Arquitetura

O projeto segue uma arquitetura em camadas:

src/main/java/com/codificar/chamados

controller:
Responsável pelas requisições HTTP e comunicação com as telas.

service:
Contém as regras de negócio da aplicação.

repository:
Responsável pela comunicação com o banco de dados.

model:
Entidades JPA do sistema.

dto:
Objetos utilizados para transferência de dados.

enums:
Enumerações de status e prioridade.

config:
Configurações iniciais e carga de dados.

A separação foi escolhida para facilitar manutenção, testes e evolução do sistema.

---

# Funcionalidades

- Cadastro de chamados
- Edição de chamados
- Visualização de detalhes
- Exclusão de chamados
- Controle de status
- Controle de prioridade
- Cadastro de responsáveis
- Filtros por status, prioridade, responsável e texto

Também possui distribuição automática de chamados, onde o sistema identifica o responsável com menor quantidade de chamados em aberto.

---

# Regras de negócio

Os chamados possuem os estados:

- Aberto
- Em andamento
- Resolvido
- Fechado

Chamados considerados em aberto:

- Aberto
- Em andamento

Chamados resolvidos ou fechados não entram no cálculo de distribuição automática.

---

# Distribuição automática

Quando selecionada a opção "atribuir automaticamente", o sistema busca o responsável com menor quantidade de chamados ativos.

Essa decisão foi tomada para evitar concentração de chamados em apenas um responsável.

---

# Como executar o projeto

## Pré-requisitos

Instalar:

- Java 21
- Maven

Verificar:

java -version

mvn -version

---

# Executando pelo terminal

Clonar o projeto:

git clone URL_DO_REPOSITORIO

Entrar na pasta:

cd chamados

Executar:

mvn spring-boot:run

Acessar:

http://localhost:8080/chamados

---

# Executando pelo Spring Tool Suite

1. Importar o projeto:

File > Import > Existing Maven Project

2. Selecionar a pasta do projeto

3. Aguardar download das dependências Maven

4. Executar:

Run As > Spring Boot App

---

# Banco de dados

O projeto utiliza H2 em memória.

Console H2:

http://localhost:8080/h2-console

Configuração:

JDBC URL:

jdbc:h2:mem:chamadosdb

Usuário:

sa

Senha:

(vazio)

---

# Dependências principais

Spring Web:
Responsável pelos controllers e requisições HTTP.

Spring Data JPA:
Responsável pela persistência dos dados.

Thymeleaf:
Responsável pela geração das páginas HTML.

Validation:
Responsável pelas validações dos formulários.

Lombok:
Redução de código repetitivo.

H2:
Banco de dados utilizado durante desenvolvimento.

---

# Decisões arquiteturais

Foi escolhido o modelo monolítico em camadas por ser adequado para um sistema interno de pequeno porte.

A aplicação foi dividida entre Controller, Service e Repository para manter responsabilidades separadas.

O uso de DTOs evita expor diretamente as entidades do banco nas telas.

O Thymeleaf foi escolhido por permitir integração simples entre Spring Boot e páginas web sem necessidade de frontend separado.

---

# Melhorias futuras

- Autenticação de usuários
- Controle de permissões
- Migração para PostgreSQL
- API REST separada
- Dashboard de indicadores
- Histórico de alterações dos chamados
