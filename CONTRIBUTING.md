# Como contribuir com o SkyIta

Obrigado por querer ajudar! 💙 Este guia explica, passo a passo, como ir de "não sei por onde começar" até "meu código está na `main`". Se algo aqui estiver confuso, abra uma issue com a label `docs`: melhorar este guia também é uma contribuição valiosa.

> English summary at the [end of this file](#english-summary).

## Sumário
1. [Primeira contribuição em 10 passos](#1-primeira-contribuição-em-10-passos)
2. [Como escolher uma issue](#2-como-escolher-uma-issue)
3. [Branches, commits e Pull Requests](#3-branches-commits-e-pull-requests)
4. [Padrões de código](#4-padrões-de-código)
5. [Banco de dados e migrations](#5-banco-de-dados-e-migrations)
6. [Testes](#6-testes)
7. [Definition of Done](#7-definition-of-done-quando-uma-issue-está-pronta)
8. [Code review](#8-code-review)
9. [Dúvidas e problemas comuns](#9-dúvidas-e-problemas-comuns)

---

## 1. Primeira contribuição em 10 passos

1. **Instale:** Java 21, Docker e Git.
2. **Faça o fork** do repositório (botão *Fork*, no canto superior direito) e clone o seu fork:
   `git clone https://github.com/SEU-USUARIO/skyita-api.git && cd skyita-api`
   *(Colaboradores com acesso direto podem clonar o repositório principal e só criar branches.)*
3. **Adicione o repositório original** como `upstream`, para receber atualizações:
   `git remote add upstream https://github.com/Attonic/skyita-api.git`
4. **Rode o projeto** (veja o [README](README.md#-como-rodar)) e confira o Swagger em http://localhost:8080/swagger-ui.html.
5. **Escolha uma issue** (seção 2) e comente **"Quero fazer"**. Espere ser atribuída a você.
6. **Atualize sua `main`:** `git checkout main && git pull upstream main`
7. **Crie uma branch** para a issue (seção 3): `git checkout -b feat/12-cadastro-de-usuario`
8. **Programe**, com commits pequenos, e **rode** `./mvnw verify`.
9. **Envie a branch:** `git push origin feat/12-cadastro-de-usuario` e abra o **Pull Request** pelo link que o GitHub mostra.
10. **Responda ao review**, ajuste o que for pedido e aguarde o merge. 🎉

## 2. Como escolher uma issue

- Filtre por **`good first issue`** se for sua primeira vez. Comece por *"Rodar o projeto e validar o ambiente"*.
- Veja a etiqueta de **dificuldade** (fácil, média, difícil) e a seção **"Depende de"** da issue: só pegue uma issue cujas dependências já foram concluídas.
- **Uma pessoa por issue.** Comente "Quero fazer" e espere a atribuição. Se ninguém responder em 24h, pode começar e avisar no comentário.
- Tem uma issue atribuída a você e não vai conseguir continuar? **Sem problema:** comente avisando, para outra pessoa assumir. Issue parada por mais de 7 dias sem aviso volta para a fila.
- Quer propor algo novo? Abra uma issue com o modelo *"Sugerir uma funcionalidade"* e aguarde a conversa antes de programar.
- Ficou com dúvida sobre o que a issue pede? **Pergunte nos comentários antes de programar.** Isso economiza o tempo de todo mundo.

## 3. Branches, commits e Pull Requests

### Nome da branch
`tipo/numero-da-issue-descricao-curta`

| Tipo | Quando usar | Exemplo |
|---|---|---|
| `feat` | funcionalidade nova | `feat/12-cadastro-de-usuario` |
| `fix` | correção de bug | `fix/48-erro-no-login` |
| `docs` | só documentação | `docs/7-guia-de-deploy` |
| `test` | só testes | `test/9-integracao-testcontainers` |
| `chore` | build, CI, dependências | `chore/5-formatacao` |
| `refactor` | reorganizar sem mudar comportamento | `refactor/21-usar-manytoone` |

### Mensagem de commit ([Conventional Commits](https://www.conventionalcommits.org/pt-br/))
`tipo(escopo): resumo no imperativo, em português`

```
feat(auth): adiciona cadastro de usuário
fix(spot): corrige filtro por poluição luminosa
docs: explica como rodar os testes
test(event): cobre confirmação de presença duplicada
```

Commits pequenos e frequentes são melhores do que um commit gigante.

### Pull Request
- **Título** no mesmo padrão dos commits.
- No corpo, escreva **`Fecha #número`** para a issue fechar sozinha quando o PR entrar.
- Preencha o template: *o que mudou*, *como testar* e o checklist.
- **PR pequeno e focado em uma issue.** Não misture refatorações não relacionadas.
- Abra como **Draft** se quiser feedback antes de terminar.
- Mantenha sua branch atualizada: `git fetch upstream && git rebase upstream/main`. Em caso de conflito, peça ajuda no PR.
- O merge é feito com **squash**: todos os seus commits viram um só na `main`.

## 4. Padrões de código

- **Idioma:** o código (classes, métodos, variáveis) fica em **inglês**; mensagens de erro para o usuário, documentação e comentários ficam em **português**.
- **Estrutura por feature:** `io.github.skyita.<feature>` com `Controller`, `Service`, `Repository`, entidade e DTOs no mesmo pacote.
- **Controller fino:** só recebe a requisição, valida (`@Valid`) e chama o service. Regra de negócio vive no **Service**.
- **DTOs são `record`s** e a API nunca expõe entidades JPA diretamente.
- **Validação** com Bean Validation (`@NotBlank`, `@Size`...) nos DTOs de entrada.
- **Erros:** lance `NotFoundException` (404) e `ConflictException` (409) do pacote `common`; o `ApiExceptionHandler` converte em resposta padronizada. Não monte JSON de erro na mão.
- **Rotas** sempre começam com `/api/v1/`, em inglês e no plural: `/api/v1/spots`, `/api/v1/events/{id}/rsvp`.
- **Paginação** em toda listagem (`Pageable`, `@PageableDefault`).
- **Injeção por construtor** (nada de `@Autowired` em campo).
- **Segredos** (senhas, tokens, chaves de API) **nunca** vão para o Git. Use variáveis de ambiente e documente-as no `.env.example`.
- Sem código comentado e sem `System.out.println`: use SLF4J (`log.info(...)`).
- Pode usar Lombok em entidades (`@Getter`, `@Setter`, `@NoArgsConstructor`). Em DTOs, prefira `record`.

## 5. Banco de dados e migrations

O schema é controlado pelo **Flyway** (`src/main/resources/db/migration`). O Hibernate só **valida** (`ddl-auto: validate`), nunca altera o banco.

- Para criar ou mudar tabelas, crie **um arquivo novo**: `V<próximo número>__descricao_curta.sql` (ex.: `V3__create_observation_spots.sql`).
- **Nunca edite uma migration que já foi para a `main`.** Se errou, crie uma migration nova que corrige.
- Dois PRs podem escolher o mesmo número de versão. Quem abrir o PR depois renumera a sua migration antes do merge.
- Nomes de tabelas e colunas em `snake_case`, tabelas no plural.
- Sempre defina chaves primárias, chaves estrangeiras e `NOT NULL`/`CHECK` quando fizer sentido.

## 6. Testes

Todo PR com código novo precisa de testes.

| Tipo | Ferramenta | Quando |
|---|---|---|
| Unitário | JUnit 5 + Mockito | Regras de negócio no service (rápido, sem Spring). Veja `ApiExceptionHandlerTest` |
| Integração | `@SpringBootTest` + Testcontainers (PostgreSQL) | Fluxos completos: controller → service → banco |

- Nome do teste descreve o comportamento: `usuarioComumNaoEditaLocalDeOutro()`.
- Padrão **Arrange / Act / Assert** (preparar, executar, verificar).
- Um teste não depende de outro.
- Rode tudo com `./mvnw verify`. O CI roda o mesmo comando em todo PR; PR com CI vermelho não é mesclado.

## 7. Definition of Done (quando uma issue está pronta)

- [ ] Todos os **critérios de aceite** da issue estão atendidos
- [ ] `./mvnw verify` passa (build + testes) e o CI está verde
- [ ] Testes novos cobrem o comportamento (caminho feliz **e** erros principais)
- [ ] Migrations novas criadas (sem editar antigas)
- [ ] Endpoints novos aparecem no Swagger com descrição clara
- [ ] README/documentação atualizados se algo mudou para quem usa ou desenvolve
- [ ] Nenhum segredo commitado
- [ ] PR revisado e aprovado por pelo menos **1 pessoa**

## 8. Code review

**Quem abre o PR:** seja paciente e gentil com os comentários. Review não é crítica pessoal: é aprendizado mútuo. Responda cada comentário (ajustando o código ou explicando o porquê) e marque como resolvido.

**Quem revisa:** qualquer pessoa pode (e deve!) revisar PRs, mesmo iniciantes. Perguntar "por que foi feito assim?" já é uma ótima contribuição. Verifique:
- A issue foi atendida? Os critérios de aceite foram cumpridos?
- Há testes? Eles testam o que importa?
- O código é legível e segue os padrões da seção 4?
- Há risco de segurança (SQL montado na mão, segredo exposto, rota sem proteção)?

Seja específico, explique o motivo e sugira alternativas. Use frases como "que tal...?" em vez de ordens.

## 9. Dúvidas e problemas comuns

- **A porta 5432 ou 8080 já está em uso:** pare o outro serviço ou mude a porta no `docker-compose.yml`.
- **`./mvnw: Permission denied`:** rode `chmod +x mvnw`.
- **A API não conecta no banco:** confirme que o container `db` está de pé (`docker compose ps`) e que o `.env` existe.
- **Conflito de merge:** `git fetch upstream && git rebase upstream/main`, resolva os arquivos marcados e continue com `git rebase --continue`. Travou? Peça ajuda no PR.
- **Quero ajuda de verdade:** comente na issue marcando quem está na revisão, ou abra uma issue de dúvida. Ninguém nasce sabendo. 🙂

---

## English summary

1. Fork the repo, clone it and add `upstream`.
2. Pick an issue (start with a `good first issue`) and comment **"Quero fazer"** ("I'll take it"). Wait to be assigned.
3. Create a branch `type/<issue-number>-short-description` (e.g. `feat/12-user-signup`).
4. Use Conventional Commits (`feat(auth): add user signup`).
5. Code, write tests, and run `./mvnw verify`. Code identifiers are in English; user-facing messages and docs are in Portuguese.
6. Schema changes only through **new** Flyway migrations (`V<n>__description.sql`); never edit existing ones.
7. Open a PR with `Fecha #<issue>` (or `Closes #<issue>`), fill in the template, keep it small, and respond to review. At least one approval and a green CI are required; merges are squash merges.
