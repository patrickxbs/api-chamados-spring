# API de chamados — Trabalho 02

Evolução do Trabalho 01 da disciplina Linguagens para Aplicação Comercial, professor Joselito Júnior.

Esta versão substitui o ArrayList por PostgreSQL e Spring Data JPA, preservando os oito endpoints e os JSONs do Trabalho 01. Atualização e exclusão também estão disponíveis, completando as operações CRUD.

## Versões

- [`trabalho-01`](https://github.com/patrickxbs/api-chamados-spring/tree/trabalho-01): tag da entrega com dados em memória.
- [`trabalho-02`](https://github.com/patrickxbs/api-chamados-spring/tree/trabalho-02): tag publicada da entrega com PostgreSQL, Spring Data JPA, CRUD e DTOs.
- [`feat/trabalho-02`](https://github.com/patrickxbs/api-chamados-spring/tree/feat/trabalho-02): branch de evolução do Trabalho 02.
- [Documentação e evidências históricas do Trabalho 01](docs/trabalho-01.md).

Para a entrega pelo Google Forms, informe os nomes completos e as matrículas dos integrantes e o [link direto da versão Trabalho 02](https://github.com/patrickxbs/api-chamados-spring/tree/trabalho-02). A branch padrão do repositório ainda corresponde ao Trabalho 01. As alterações entre as entregas podem ser consultadas na [comparação entre as tags](https://github.com/patrickxbs/api-chamados-spring/compare/trabalho-01...trabalho-02).

## Executar

Requer JDK 17 ou superior e Docker com Compose. O Maven Wrapper está incluído.

Crie o arquivo de configuração local:

```bash
cp .env.example .env
```

Configure `POSTGRES_DB` (banco), `SPRING_DATASOURCE_USERNAME` (usuário), `SPRING_DATASOURCE_PASSWORD` (senha) e `POSTGRES_PORT` (porta local) no `.env`. O Docker Compose lê esse arquivo automaticamente e a API também o carrega ao iniciar pela pasta do projeto. O `.env` é ignorado pelo Git; somente o `.env.example`, sem senha, deve ser versionado. Em um banco já existente, use a senha atual: alterar o `.env` não altera a senha gravada no volume do PostgreSQL.

Depois, inicie o banco e a aplicação:

```bash
docker compose up -d --wait
./mvnw spring-boot:run
```

Para parar o banco preservando os dados:

```bash
docker compose down
```

O volume `chamados_data` mantém os registros. `docker compose down -v` apaga os dados.

## Endpoints

Consulte [as saídas reais dos endpoints](docs/evidencias-crud.md) para as requisições executadas nos dez endpoints, com os JSONs retornados, códigos HTTP e respostas de erro.

| Método | Caminho                            | Resposta                                       |
| ------ | ---------------------------------- | ---------------------------------------------- |
| GET    | `/chamados`                        | Lista de chamados                              |
| GET    | `/chamados/{id}`                   | Chamado, ou 404                                |
| GET    | `/chamados/setor?nome=financeiro`  | Busca parcial sem distinção de caixa           |
| GET    | `/chamados/prioridade?nivel=alta`  | Filtro de prioridade                           |
| GET    | `/chamados/busca?texto=impressora` | Busca parcial no título sem distinção de caixa |
| GET    | `/chamados/criticos`               | ALTA e status diferente de RESOLVIDO           |
| GET    | `/chamados/resumo`                 | abertos, emAndamento, resolvidos e total       |
| POST   | `/chamados`                        | Chamado criado, HTTP 201                       |
| PUT    | `/chamados/{id}`                   | Chamado atualizado, HTTP 200, ou 404           |
| DELETE | `/chamados/{id}`                   | Excluído, HTTP 204 sem corpo, ou 404           |

## Análise técnica da persistência

`Chamado` passou de record para classe com `@Entity`, construtor sem argumentos, getters/setters e ID gerado pelo PostgreSQL (`IDENTITY`). Prioridade e status são gravados como texto (`EnumType.STRING`). Os DTOs continuam records no pacote dto, preservando o formato JSON; a entidade descreve a tabela e os DTOs descrevem a entrada/saída da API.

O Controller recebe HTTP e delega ao Service, que retorna os DTOs de resposta prontos. A conversão da entidade para `ChamadoResponse` acontece no Service. O Service usa `ChamadoRepository`, que estende `JpaRepository`: o Spring Data gera as operações e consultas a partir dos métodos declarados. A aplicação não guarda mais uma coleção de chamados nem um contador de IDs. Listas retornadas pelo Repository são resultados de consultas ao banco.

O Hibernate converte as operações em SQL e o PostgreSQL grava os registros em disco. Reiniciar a API não apaga a tabela; `ddl-auto=update` preserva os dados. A aplicação não cadastra dados automaticamente ao iniciar. Em um banco novo, a listagem começa vazia; os chamados devem ser cadastrados pelo POST. Para atender à atividade, cadastre pelo menos 10 chamados fictícios para a demonstração. Registros já existentes no PostgreSQL são preservados.

## Evidências do Trabalho 02

Em 05/12/2026, foram documentadas [37 requisições reais com as saídas registradas](docs/evidencias-crud.md), cobrindo os dez endpoints, erros 400/404, validação dos dados de entrada, CRUD e persistência após reiniciar a API. Um POST de cadastro é mostrado em detalhe; mais nove requisições POST foram feitas para popular o banco, completando dez chamados fictícios; o chamado temporário do CRUD foi excluído.

Antes da remoção da carga automática de dados, foram verificadas 14 requisições reais, cobrindo os oito endpoints, ID inexistente, buscas sem resultado e persistência após encerrar e iniciar novamente a API. O chamado criado permaneceu com o mesmo ID e dados; o total ficou em 11, sem duplicar a carga inicial que existia naquele momento. Essas evidências registram aquela execução; com o banco vazio e sem carga automática, os resultados dependerão dos cadastros feitos pelo POST.

As evidências do Trabalho 01 estão no documento histórico indicado acima. O arquivo de [evidências dos endpoints](docs/evidencias-crud.md) reúne as respostas reais dos dez endpoints com PostgreSQL, a confirmação de persistência após reiniciar a API e o roteiro para repetir o teste. A [gravação da demonstração](docs/videos/persistencia-postgresql.mov) está no repositório.

## Atualização e exclusão

O PUT recebe o mesmo DTO de entrada usado pelo POST (`NovoChamadoRequest`), com todos os campos: titulo, solicitante, setor, prioridade e status. O ID vem da URL. O Service busca o registro existente pelo Repository, altera seus campos e salva mantendo o ID. A resposta é HTTP 200 com `ChamadoResponse`. O PUT não cria registros quando o ID não existe: retorna HTTP 404 com `{"erro":"Chamado não encontrado"}`.

No POST e no PUT, título, solicitante e setor são obrigatórios e têm limites de 200, 120 e 100 caracteres, respectivamente. Prioridade e status também são obrigatórios. Quando esses requisitos falham em um JSON legível, a validação do DTO retorna HTTP 400 com os campos inválidos na propriedade `erro`.

O DELETE primeiro consulta o registro pelo Repository e depois o remove do banco dentro de uma transação. Retorna HTTP 204 sem corpo. Caso o ID não exista, retorna HTTP 404 com o mesmo JSON de erro. Consultar um chamado excluído também retorna 404.

A consulta por ID, a atualização e a exclusão buscam a entidade com `findById` do Repository e lançam um erro 404 se ela não existir. A consulta converte a entidade em DTO; atualização e exclusão usam a entidade para salvar ou remover o registro. O `ApiExceptionHandler` centraliza a transformação desses erros em respostas HTTP com o campo `erro`, evitando repetir essa montagem no Controller.
