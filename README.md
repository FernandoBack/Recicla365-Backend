♻️ Recicla365 - Backend API

API REST desenvolvida para facilitar o gerenciamento de compensação de carbono de empresas parceiras. Este projeto é o MVP (Minimum Viable Product) do Back-End da plataforma Recicla365.

🚀 Tecnologias Utilizadas

Linguagem: Java 17

Framework: Spring Boot 3

Spring Web (API REST)

Spring Data JPA (Persistência)

Spring Security (Autenticação e Autorização)

Bean Validation (Validação de DTOs)

Banco de Dados: PostgreSQL

Gerenciador de Dependências: Maven

Segurança: JWT (JSON Web Token) e BCrypt

🏗️ Arquitetura e Padrões

O projeto segue estritamente a arquitetura em camadas e boas práticas de desenvolvimento:

Padrão de Camadas: Controller ➡️ Service ➡️ Repository.

DTOs (Data Transfer Objects): Utilizados obrigatoriamente para entrada e saída de dados, desacoplando a API das entidades de banco.

Tratamento de Exceções: Uso de EntityNotFoundException e validações de regras de negócio.

Clean Code: Nomenclatura clara e métodos focados.

Sem Lombok: Getters, Setters e Construtores implementados manualmente para garantir compatibilidade e clareza.

✅ Funcionalidades Implementadas

O sistema atende a 100% dos requisitos solicitados, incluindo os pontos extras.

Funcionalidades Core

[x] CRUD de Clientes: Gestão de empresas parceiras.

[x] CRUD de Categorias: Organização de materiais (inclui filtro por categoria pai).

[x] CRUD de Materiais: Cadastro de itens recicláveis com percentual de compensação (inclui filtro por categoria).

[x] CRUD de Usuários: Gestão de acesso vinculada a clientes.

[x] Declarações: Lógica complexa de cálculo automático de toneladas a compensar com base nos materiais declarados.

🏆 Pontos Extras (Implementados)

[x] Dashboard: Endpoint analítico que consolida os totais de toneladas por material.

[x] Segurança Avançada (JWT): Autenticação via Token.

[x] Controle de Acesso (ACL):

ADMIN: Acesso total ao sistema.

USER: Acesso restrito (vê apenas declarações e dashboard da sua própria empresa).

⚙️ Como Executar

Pré-requisitos

Java 17 instalado.

PostgreSQL rodando na porta 5432.

Banco de dados criado com o nome recicla365.

Configuração do Banco

No arquivo src/main/resources/application.properties, ajuste seu usuário e senha se necessário:

spring.datasource.url=jdbc:postgresql://localhost:5432/recicla365
spring.datasource.username=postgres
spring.datasource.password=sua_senha


Inicialização

Clone o repositório.

Execute o projeto via IDE (IntelliJ/Eclipse) ou via terminal:

./mvnw spring-boot:run


O sistema criará automaticamente as tabelas e um usuário ADMIN padrão.

🔑 Acesso Inicial (Seed)

Ao rodar a aplicação pela primeira vez, o sistema cria automaticamente o superusuário:

Usuário: admin

Senha: admin

Perfil: ADMIN

Utilize este usuário na rota /login para obter o primeiro Token JWT e cadastrar os demais dados.

🔗 Endpoints Principais

Recurso

Método

Descrição

Acesso

/login

POST

Autenticação e geração de Token

Público

/clientes

POST

Cadastro de Empresa (Sign-up)

Público

/dashboard

GET

Totais consolidados por material

Admin/User

/declaracoes

POST

Cria declaração (com cálculo auto)

Admin/User

/usuarios

POST

Cria novos usuários

Admin

Desenvolvido individualmente para o Módulo 2 -