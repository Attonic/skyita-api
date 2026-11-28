# 🔭 SkyIta

> **API aberta e colaborativa para quem gosta de olhar para o céu de Itapecuru-Mirim (MA).**
> Projeto open source feito por estudantes, para estudantes. 🇧🇷 · [English version](README.en.md)

![Java](https://img.shields.io/badge/Java-21-orange) ![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4-6DB33F) ![PostgreSQL](https://img.shields.io/badge/PostgreSQL-17-336791) ![License](https://img.shields.io/badge/license-MIT-blue) ![PRs welcome](https://img.shields.io/badge/PRs-welcome-brightgreen)

## 💡 O que é o SkyIta?

O SkyIta ajuda a comunidade de Itapecuru-Mirim a **observar, registrar e combinar** observações do céu:

- 🌌 **Céu de hoje:** o que dá para ver esta noite daqui (Lua, planetas, passagens da ISS).
- 📍 **Locais de observação:** praças, beira do rio, sítios com pouca luz. A comunidade sugere e a moderação aprova.
- 📓 **Diário de observações:** cada pessoa registra o que viu, onde viu e dá uma nota.
- 📅 **Eventos:** chuvas de meteoros, eclipses e encontros da turma, com confirmação de presença.
- 🔔 **Alertas:** "me avise quando a ISS passar bem alto sobre Itapecuru".

### Por que Itapecuru-Mirim?

A cidade fica perto da linha do Equador, então dá para ver quase todo o céu, dos dois hemisférios. Além disso, o Maranhão tem o Centro de Lançamento de Alcântara. É um ótimo lugar para olhar para cima, e um ótimo tema para aprender a construir software de verdade em equipe.

### 🎯 Objetivo do projeto

Este repositório existe para **aprendermos juntos**: cada funcionalidade vira uma *issue* bem explicada, com história de usuário e critérios de aceite, para qualquer pessoa da turma pegar, implementar e aprender com a revisão dos colegas (Git, Spring Boot, testes, Docker, CI, Angular, deploy...).

## 🧰 Stack

| Camada | Tecnologia |
|---|---|
| Linguagem | Java 21 |
| Framework | Spring Boot 4 (Web MVC, Validation, Data JPA, Actuator) |
| Banco | PostgreSQL 17 + Flyway (migrations) |
| Documentação da API | springdoc / Swagger UI |
| Build | Maven (wrapper incluso) |
| Infra local | Docker e Docker Compose |
| CI | GitHub Actions |
| Front (futuro) | Angular |

## 🚀 Como rodar

**Pré-requisitos:** [Java 21](https://adoptium.net/) e [Docker](https://docs.docker.com/get-docker/). Não precisa instalar Maven nem PostgreSQL.

### Opção 1: tudo no Docker (mais simples)

```bash
git clone https://github.com/Attonic/skyita-api.git
cd skyita-api
cp .env.example .env
docker compose up --build
```

### Opção 2: banco no Docker, API pela IDE (melhor para desenvolver)

```bash
cp .env.example .env
docker compose up db        # só o PostgreSQL
./mvnw spring-boot:run      # em outro terminal
```

### Conferindo se deu certo

| O quê | Endereço |
|---|---|
| Swagger UI (documentação interativa) | http://localhost:8080/swagger-ui.html |
| Saúde da aplicação | http://localhost:8080/actuator/health (deve responder `{"status":"UP"}`) |

### Rodando os testes

```bash
./mvnw verify
```

## 🗂️ Estrutura do projeto

```
skyita-api/
├── src/main/java/io/github/skyita/
│   ├── SkyitaApplication.java     # ponto de entrada
│   ├── common/                    # exceções, tratamento de erros, config do OpenAPI
│   └── <feature>/                 # (a criar) user, spot, observation, event, sky, alert...
├── src/main/resources/
│   ├── application.yml            # configuração (valores sensíveis vêm do ambiente)
│   └── db/migration/              # migrations do Flyway: V1__..., V2__...
├── src/test/java/                 # testes
├── docker-compose.yml             # PostgreSQL + API
├── Dockerfile
└── .github/                       # CI, templates de issue e PR
```

**Regra de ouro:** organizamos o código **por funcionalidade** (um pacote por feature, com controller, service, repository, DTOs e entidade juntos), e não por camada. Assim, duas pessoas trabalham em features diferentes sem conflito de merge.

## 🗺️ Roadmap

Todo o trabalho está nas [Issues](../../issues), organizado em **épicos** (grandes objetivos) e **milestones** (fases). Cada épico é uma issue com a lista das issues filhas.

| Fase | Épico | O que entrega |
|---|---|---|
| 1 | Fundação e qualidade técnica | Ambiente rodando, testes de integração, formatação, perfis de configuração |
| 2 | Usuários e autenticação | Cadastro, login com JWT, perfis USER/ADMIN, segurança das rotas |
| 3 | Locais de observação | CRUD de locais, aprovação por admin, busca, "perto de mim", fotos |
| 4 | Diário de observações | Registro das observações, filtros, estatísticas, exportação |
| 5 | Eventos e encontros | CRUD de eventos, confirmação de presença, calendário (.ics) |
| 6 | Céu de hoje | Dados de Lua, planetas e ISS, cache, endpoint `/sky/tonight` |
| 7 | Alertas | Alertas por e-mail e Telegram |
| 8 | Frontend (Angular) | Telas de tudo acima, mapa, painel admin, mobile |
| 9 | Operação, deploy e comunidade | Docker otimizado, deploy, observabilidade, segurança, release 1.0 |

## 🤝 Como colaborar

Qualquer pessoa pode ajudar, mesmo sem experiência. Resumo:

1. Abra a aba **Issues** e filtre por **`good first issue`** (tarefas pequenas, ótimas para a primeira contribuição). Comece pela primeira da lista: *"Rodar o projeto e validar o ambiente"*.
2. Comente na issue **"Quero fazer"** e espere ser atribuída a você.
3. Crie uma branch, programe, rode `./mvnw verify` e abra um **Pull Request** com `Fecha #número`.
4. Um colega revisa, você ajusta, e o código entra na `main`. 🎉

📖 O passo a passo completo, com padrões de commit, branch, código e testes, está no **[CONTRIBUTING.md](CONTRIBUTING.md)**.

Etiquetas das issues:

| Etiqueta | Significado |
|---|---|
| `good first issue` | Boa para quem está começando |
| `help wanted` | Precisamos de ajuda aqui |
| `dificuldade: fácil / média / difícil` | Nível esperado |
| `backend` · `frontend` · `database` · `devops` · `docs` · `testing` · `security` | Área |
| `epic` | Issue "pai" que agrupa várias outras |

## 📜 Licença e conduta

- Licença [MIT](LICENSE): use, estude e modifique à vontade.
- Todas as pessoas que participam devem seguir o nosso [Código de Conduta](CODE_OF_CONDUCT.md).

## 👥 Autoria

Criado por [Antonio Cleison](https://github.com/Attonic) e mantido pela comunidade. Veja a lista de [contribuidores](../../graphs/contributors). ⭐ Se o projeto te ajudou, deixe uma estrela!
