# Evidências do Trabalho 02 — 05/12/2026

O banco foi criado vazio para esta execução. Foram cadastrados dez chamados fictícios por POST e um chamado temporário para testar PUT e DELETE. Ao final, os dez chamados iniciais permaneceram inalterados. A API foi encerrada e iniciada novamente, mantendo o banco em execução; a última consulta confirmou a mesma listagem, com IDs e dados iguais.

Estão detalhadas abaixo **28 requisições reais**, além de nove cadastros resumidos para popular o banco, totalizando **37 requisições documentadas** com verificações dos códigos HTTP e, nos casos de sucesso e erros de negócio, dos conteúdos retornados. A cobertura inclui os dez endpoints, filtros, buscas sem resultado, atualização sem criar registro adicional, exclusão, validação dos dados de entrada e persistência.

Os corpos das respostas reais abaixo foram apenas formatados para leitura.

## Resumo das requisições

| Nº  | Método | Caminho                                   | HTTP |
| --- | ------ | ----------------------------------------- | ---- |
| 1   | GET    | `/chamados`                               | 200  |
| 2   | POST   | `/chamados`                               | 201  |
| 3   | GET    | `/chamados`                               | 200  |
| 4   | GET    | `/chamados/1`                             | 200  |
| 5   | GET    | `/chamados/999999999`                     | 404  |
| 6   | GET    | `/chamados/setor?nome=fInAnCeIrO`         | 200  |
| 7   | GET    | `/chamados/setor?nome=fin`                | 200  |
| 8   | GET    | `/chamados/prioridade?nivel=alta`         | 200  |
| 9   | GET    | `/chamados/busca?texto=IMPRESSORA`        | 200  |
| 10  | GET    | `/chamados/busca?texto=termo-inexistente` | 200  |
| 11  | GET    | `/chamados/criticos`                      | 200  |
| 12  | GET    | `/chamados/resumo`                        | 200  |
| 13  | POST   | `/chamados`                               | 201  |
| 14  | PUT    | `/chamados/11`                            | 200  |
| 15  | GET    | `/chamados/11`                            | 200  |
| 16  | GET    | `/chamados/resumo`                        | 200  |
| 17  | PUT    | `/chamados/999999999`                     | 404  |
| 18  | DELETE | `/chamados/11`                            | 204  |
| 19  | GET    | `/chamados/11`                            | 404  |
| 20  | DELETE | `/chamados/11`                            | 404  |
| 21  | GET    | `/chamados/prioridade?nivel=urgente`      | 400  |
| 22  | GET    | `/chamados/setor`                         | 400  |
| 23  | GET    | `/chamados/abc`                           | 400  |
| 24  | GET    | `/chamados`                               | 200  |
| 25  | GET    | `/chamados`                               | 200  |
| 26 | POST | `/chamados` | 400 |
| 27 | PUT | `/chamados/1` | 400 |
| 28 | POST | `/chamados` | 400 |

## 1. Banco novo: lista vazia

Data: `2026-12-05T11:17:24.136320-03:00`.

Requisição: `GET http://localhost:8080/chamados`.

Resposta: **HTTP 200**.

```json
[]
```

Explicação: A listagem retorna uma lista vazia porque o banco acabou de ser criado e ainda não recebeu cadastros.

## 2. Cadastro inicial: Computador não liga

Data: `2026-12-05T11:17:24.219998-03:00`.

Requisição: `POST http://localhost:8080/chamados`.

Corpo enviado (`Content-Type: application/json`):

```json
{
  "titulo": "Computador não liga",
  "solicitante": "Ana Souza",
  "setor": "Financeiro",
  "prioridade": "ALTA",
  "status": "ABERTO"
}
```

Resposta: **HTTP 201**.

```json
{
  "id": 1,
  "titulo": "Computador não liga",
  "solicitante": "Ana Souza",
  "setor": "Financeiro",
  "prioridade": "ALTA",
  "status": "ABERTO"
}
```

Explicação: O chamado foi cadastrado no PostgreSQL e recebeu o ID 1 gerado pelo banco. O HTTP 201 confirma a criação.

Após esse cadastro, foram feitas **mais nove requisições POST** para popular o banco com chamados de diferentes setores, prioridades e status. Todas retornaram **HTTP 201**, completando dez chamados. As requisições seguem o mesmo formato do exemplo acima.

## 3. Listar os dez chamados cadastrados

Data: `2026-12-05T11:17:24.273676-03:00`.

Requisição: `GET http://localhost:8080/chamados`.

Resposta: **HTTP 200**.

```json
[
  {
    "id": 1,
    "titulo": "Computador não liga",
    "solicitante": "Ana Souza",
    "setor": "Financeiro",
    "prioridade": "ALTA",
    "status": "ABERTO"
  },
  {
    "id": 2,
    "titulo": "Impressora sem conexão",
    "solicitante": "Bruno Lima",
    "setor": "Recursos Humanos",
    "prioridade": "MEDIA",
    "status": "EM_ANDAMENTO"
  },
  {
    "id": 3,
    "titulo": "Acesso ao sistema bloqueado",
    "solicitante": "Carla Reis",
    "setor": "Financeiro",
    "prioridade": "ALTA",
    "status": "EM_ANDAMENTO"
  },
  {
    "id": 4,
    "titulo": "Instalar editor de texto",
    "solicitante": "Diego Alves",
    "setor": "Marketing",
    "prioridade": "BAIXA",
    "status": "RESOLVIDO"
  },
  {
    "id": 5,
    "titulo": "Rede instável no escritório",
    "solicitante": "Elisa Costa",
    "setor": "Comercial",
    "prioridade": "ALTA",
    "status": "ABERTO"
  },
  {
    "id": 6,
    "titulo": "Configurar e-mail corporativo",
    "solicitante": "Felipe Rocha",
    "setor": "Operações",
    "prioridade": "MEDIA",
    "status": "RESOLVIDO"
  },
  {
    "id": 7,
    "titulo": "Teclado com teclas defeituosas",
    "solicitante": "Giovana Melo",
    "setor": "Marketing",
    "prioridade": "BAIXA",
    "status": "ABERTO"
  },
  {
    "id": 8,
    "titulo": "VPN não conecta",
    "solicitante": "Heitor Nunes",
    "setor": "Tecnologia",
    "prioridade": "ALTA",
    "status": "RESOLVIDO"
  },
  {
    "id": 9,
    "titulo": "Monitor piscando",
    "solicitante": "Isabela Dias",
    "setor": "Financeiro",
    "prioridade": "MEDIA",
    "status": "EM_ANDAMENTO"
  },
  {
    "id": 10,
    "titulo": "Solicitar acesso à pasta compartilhada",
    "solicitante": "João Pedro",
    "setor": "Recursos Humanos",
    "prioridade": "BAIXA",
    "status": "ABERTO"
  }
]
```

Explicação: A resposta contém os dez chamados cadastrados para a demonstração, ordenados pelo ID.

## 4. Consultar chamado existente

Data: `2026-12-05T11:17:24.287106-03:00`.

Requisição: `GET http://localhost:8080/chamados/1`.

Resposta: **HTTP 200**.

```json
{
  "id": 1,
  "titulo": "Computador não liga",
  "solicitante": "Ana Souza",
  "setor": "Financeiro",
  "prioridade": "ALTA",
  "status": "ABERTO"
}
```

Explicação: O ID 1 existe e a consulta retorna seus seis campos em um objeto JSON.

## 5. Consultar ID inexistente

Data: `2026-12-05T11:17:24.296546-03:00`.

Requisição: `GET http://localhost:8080/chamados/999999999`.

Resposta: **HTTP 404**.

```json
{
  "erro": "Chamado não encontrado"
}
```

Explicação: Como o ID informado não existe, a API retorna HTTP 404 com a mensagem de chamado não encontrado.

## 6. Setor sem distinção de caixa

Data: `2026-12-05T11:17:24.332462-03:00`.

Requisição: `GET http://localhost:8080/chamados/setor?nome=fInAnCeIrO`.

Resposta: **HTTP 200**.

```json
[
  {
    "id": 1,
    "titulo": "Computador não liga",
    "solicitante": "Ana Souza",
    "setor": "Financeiro",
    "prioridade": "ALTA",
    "status": "ABERTO"
  },
  {
    "id": 3,
    "titulo": "Acesso ao sistema bloqueado",
    "solicitante": "Carla Reis",
    "setor": "Financeiro",
    "prioridade": "ALTA",
    "status": "EM_ANDAMENTO"
  },
  {
    "id": 9,
    "titulo": "Monitor piscando",
    "solicitante": "Isabela Dias",
    "setor": "Financeiro",
    "prioridade": "MEDIA",
    "status": "EM_ANDAMENTO"
  }
]
```

Explicação: O filtro retorna os três chamados do Financeiro mesmo com letras maiúsculas e minúsculas misturadas no parâmetro.

## 7. Setor por trecho

Data: `2026-12-05T11:17:24.339357-03:00`.

Requisição: `GET http://localhost:8080/chamados/setor?nome=fin`.

Resposta: **HTTP 200**.

```json
[
  {
    "id": 1,
    "titulo": "Computador não liga",
    "solicitante": "Ana Souza",
    "setor": "Financeiro",
    "prioridade": "ALTA",
    "status": "ABERTO"
  },
  {
    "id": 3,
    "titulo": "Acesso ao sistema bloqueado",
    "solicitante": "Carla Reis",
    "setor": "Financeiro",
    "prioridade": "ALTA",
    "status": "EM_ANDAMENTO"
  },
  {
    "id": 9,
    "titulo": "Monitor piscando",
    "solicitante": "Isabela Dias",
    "setor": "Financeiro",
    "prioridade": "MEDIA",
    "status": "EM_ANDAMENTO"
  }
]
```

Explicação: O trecho "fin" também encontra os três chamados do Financeiro, confirmando a busca parcial pelo setor.

## 8. Prioridade alta

Data: `2026-12-05T11:17:24.349571-03:00`.

Requisição: `GET http://localhost:8080/chamados/prioridade?nivel=alta`.

Resposta: **HTTP 200**.

```json
[
  {
    "id": 1,
    "titulo": "Computador não liga",
    "solicitante": "Ana Souza",
    "setor": "Financeiro",
    "prioridade": "ALTA",
    "status": "ABERTO"
  },
  {
    "id": 3,
    "titulo": "Acesso ao sistema bloqueado",
    "solicitante": "Carla Reis",
    "setor": "Financeiro",
    "prioridade": "ALTA",
    "status": "EM_ANDAMENTO"
  },
  {
    "id": 5,
    "titulo": "Rede instável no escritório",
    "solicitante": "Elisa Costa",
    "setor": "Comercial",
    "prioridade": "ALTA",
    "status": "ABERTO"
  },
  {
    "id": 8,
    "titulo": "VPN não conecta",
    "solicitante": "Heitor Nunes",
    "setor": "Tecnologia",
    "prioridade": "ALTA",
    "status": "RESOLVIDO"
  }
]
```

Explicação: São retornados os quatro chamados de prioridade ALTA. O chamado de ID 8 aparece mesmo resolvido, pois o filtro considera apenas a prioridade.

## 9. Busca no título

Data: `2026-12-05T11:17:24.355023-03:00`.

Requisição: `GET http://localhost:8080/chamados/busca?texto=IMPRESSORA`.

Resposta: **HTTP 200**.

```json
[
  {
    "id": 2,
    "titulo": "Impressora sem conexão",
    "solicitante": "Bruno Lima",
    "setor": "Recursos Humanos",
    "prioridade": "MEDIA",
    "status": "EM_ANDAMENTO"
  }
]
```

Explicação: A busca encontra o chamado de impressora pelo trecho do título, sem diferenciar maiúsculas e minúsculas.

## 10. Busca sem resultado

Data: `2026-12-05T11:17:24.360645-03:00`.

Requisição: `GET http://localhost:8080/chamados/busca?texto=termo-inexistente`.

Resposta: **HTTP 200**.

```json
[]
```

Explicação: A consulta foi válida, mas nenhum título contém o termo informado; por isso retorna HTTP 200 com uma lista vazia.

## 11. Chamados críticos

Data: `2026-12-05T11:17:24.370686-03:00`.

Requisição: `GET http://localhost:8080/chamados/criticos`.

Resposta: **HTTP 200**.

```json
[
  {
    "id": 1,
    "titulo": "Computador não liga",
    "solicitante": "Ana Souza",
    "setor": "Financeiro",
    "prioridade": "ALTA",
    "status": "ABERTO"
  },
  {
    "id": 3,
    "titulo": "Acesso ao sistema bloqueado",
    "solicitante": "Carla Reis",
    "setor": "Financeiro",
    "prioridade": "ALTA",
    "status": "EM_ANDAMENTO"
  },
  {
    "id": 5,
    "titulo": "Rede instável no escritório",
    "solicitante": "Elisa Costa",
    "setor": "Comercial",
    "prioridade": "ALTA",
    "status": "ABERTO"
  }
]
```

Explicação: A lista contém os três chamados de prioridade ALTA ainda não resolvidos. O ID 8 fica fora porque seu status é RESOLVIDO.

## 12. Resumo dos dez chamados

Data: `2026-12-05T11:17:24.385209-03:00`.

Requisição: `GET http://localhost:8080/chamados/resumo`.

Resposta: **HTTP 200**.

```json
{
  "abertos": 4,
  "emAndamento": 3,
  "resolvidos": 3,
  "total": 10
}
```

Explicação: O resumo contabiliza quatro chamados abertos, três em andamento e três resolvidos, totalizando dez registros.

## 13. Cadastro temporário para o CRUD

Data: `2026-12-05T11:17:24.389775-03:00`.

Requisição: `POST http://localhost:8080/chamados`.

Corpo enviado (`Content-Type: application/json`):

```json
{
  "titulo": "Chamado temporário para teste real do CRUD",
  "solicitante": "Teste local",
  "setor": "Laboratório",
  "prioridade": "MEDIA",
  "status": "ABERTO"
}
```

Resposta: **HTTP 201**.

```json
{
  "id": 11,
  "titulo": "Chamado temporário para teste real do CRUD",
  "solicitante": "Teste local",
  "setor": "Laboratório",
  "prioridade": "MEDIA",
  "status": "ABERTO"
}
```

Explicação: Foi criado o chamado temporário de ID 11 para testar atualização e exclusão sem modificar os dez registros da demonstração.

## 14. Atualizar todos os campos

Data: `2026-12-05T11:17:24.399395-03:00`.

Requisição: `PUT http://localhost:8080/chamados/11`.

Corpo enviado (`Content-Type: application/json`):

```json
{
  "titulo": "Chamado resolvido no teste real",
  "solicitante": "Teste local atualizado",
  "setor": "Tecnologia",
  "prioridade": "BAIXA",
  "status": "RESOLVIDO"
}
```

Resposta: **HTTP 200**.

```json
{
  "id": 11,
  "titulo": "Chamado resolvido no teste real",
  "solicitante": "Teste local atualizado",
  "setor": "Tecnologia",
  "prioridade": "BAIXA",
  "status": "RESOLVIDO"
}
```

Explicação: Os cinco campos do chamado foram atualizados e o ID 11 foi mantido. A operação retorna HTTP 200 com os novos dados.

## 15. Consultar dados atualizados

Data: `2026-12-05T11:17:24.403254-03:00`.

Requisição: `GET http://localhost:8080/chamados/11`.

Resposta: **HTTP 200**.

```json
{
  "id": 11,
  "titulo": "Chamado resolvido no teste real",
  "solicitante": "Teste local atualizado",
  "setor": "Tecnologia",
  "prioridade": "BAIXA",
  "status": "RESOLVIDO"
}
```

Explicação: A consulta após o PUT retorna os dados atualizados do ID 11, confirmando que as alterações foram gravadas.

## 16. PUT preserva a quantidade de registros

Data: `2026-12-05T11:17:24.408560-03:00`.

Requisição: `GET http://localhost:8080/chamados/resumo`.

Resposta: **HTTP 200**.

```json
{
  "abertos": 4,
  "emAndamento": 3,
  "resolvidos": 4,
  "total": 11
}
```

Explicação: O total continua em 11 após o PUT, igual à quantidade após o cadastro temporário. A atualização não criou outro registro.

## 17. Atualizar ID inexistente

Data: `2026-12-05T11:17:24.412652-03:00`.

Requisição: `PUT http://localhost:8080/chamados/999999999`.

Corpo enviado (`Content-Type: application/json`):

```json
{
  "titulo": "Chamado resolvido no teste real",
  "solicitante": "Teste local atualizado",
  "setor": "Tecnologia",
  "prioridade": "BAIXA",
  "status": "RESOLVIDO"
}
```

Resposta: **HTTP 404**.

```json
{
  "erro": "Chamado não encontrado"
}
```

Explicação: O PUT com dados válidos retorna HTTP 404 porque o ID não existe, sem cadastrar um novo chamado.

## 18. Excluir chamado temporário

Data: `2026-12-05T11:17:24.419790-03:00`.

Requisição: `DELETE http://localhost:8080/chamados/11`.

Resposta: **HTTP 204**.

Sem corpo.

Explicação: O chamado temporário foi removido do banco. O HTTP 204 confirma a exclusão e não possui corpo de resposta.

## 19. Consultar chamado excluído

Data: `2026-12-05T11:17:24.423512-03:00`.

Requisição: `GET http://localhost:8080/chamados/11`.

Resposta: **HTTP 404**.

```json
{
  "erro": "Chamado não encontrado"
}
```

Explicação: A consulta ao ID 11 retorna HTTP 404 após o DELETE, confirmando que o chamado foi excluído.

## 20. Repetir exclusão

Data: `2026-12-05T11:17:24.428727-03:00`.

Requisição: `DELETE http://localhost:8080/chamados/11`.

Resposta: **HTTP 404**.

```json
{
  "erro": "Chamado não encontrado"
}
```

Explicação: Uma segunda tentativa de excluir o mesmo ID retorna HTTP 404, pois o registro já foi removido.

## 21. Filtro de prioridade inválido

Data: `2026-12-05T11:17:24.431259-03:00`.

Requisição: `GET http://localhost:8080/chamados/prioridade?nivel=urgente`.

Resposta: **HTTP 400**.

```json
{
  "erro": "Prioridade deve ser BAIXA, MEDIA ou ALTA"
}
```

Explicação: O valor "urgente" não pertence às prioridades permitidas. A API retorna HTTP 400 e informa os valores aceitos.

## 22. Parâmetro obrigatório ausente

Data: `2026-12-05T11:17:24.453418-03:00`.

Requisição: `GET http://localhost:8080/chamados/setor`.

Resposta: **HTTP 400**.

```json
{
  "timestamp": "2026-12-05T14:17:24.451Z",
  "status": 400,
  "error": "Bad Request",
  "path": "/chamados/setor"
}
```

Explicação: A consulta exige o parâmetro "nome". Sua ausência faz o Spring rejeitar a requisição com HTTP 400.

## 23. ID não numérico

Data: `2026-12-05T11:17:24.456624-03:00`.

Requisição: `GET http://localhost:8080/chamados/abc`.

Resposta: **HTTP 400**.

```json
{
  "timestamp": "2026-12-05T14:17:24.456Z",
  "status": 400,
  "error": "Bad Request",
  "path": "/chamados/abc"
}
```

Explicação: O identificador precisa ser numérico. O Spring não consegue converter "abc" em um ID e retorna HTTP 400.

## 24. Listagem final: dez registros preservados

Data: `2026-12-05T11:17:24.468939-03:00`.

Requisição: `GET http://localhost:8080/chamados`.

Resposta: **HTTP 200**.

```json
[
  {
    "id": 1,
    "titulo": "Computador não liga",
    "solicitante": "Ana Souza",
    "setor": "Financeiro",
    "prioridade": "ALTA",
    "status": "ABERTO"
  },
  {
    "id": 2,
    "titulo": "Impressora sem conexão",
    "solicitante": "Bruno Lima",
    "setor": "Recursos Humanos",
    "prioridade": "MEDIA",
    "status": "EM_ANDAMENTO"
  },
  {
    "id": 3,
    "titulo": "Acesso ao sistema bloqueado",
    "solicitante": "Carla Reis",
    "setor": "Financeiro",
    "prioridade": "ALTA",
    "status": "EM_ANDAMENTO"
  },
  {
    "id": 4,
    "titulo": "Instalar editor de texto",
    "solicitante": "Diego Alves",
    "setor": "Marketing",
    "prioridade": "BAIXA",
    "status": "RESOLVIDO"
  },
  {
    "id": 5,
    "titulo": "Rede instável no escritório",
    "solicitante": "Elisa Costa",
    "setor": "Comercial",
    "prioridade": "ALTA",
    "status": "ABERTO"
  },
  {
    "id": 6,
    "titulo": "Configurar e-mail corporativo",
    "solicitante": "Felipe Rocha",
    "setor": "Operações",
    "prioridade": "MEDIA",
    "status": "RESOLVIDO"
  },
  {
    "id": 7,
    "titulo": "Teclado com teclas defeituosas",
    "solicitante": "Giovana Melo",
    "setor": "Marketing",
    "prioridade": "BAIXA",
    "status": "ABERTO"
  },
  {
    "id": 8,
    "titulo": "VPN não conecta",
    "solicitante": "Heitor Nunes",
    "setor": "Tecnologia",
    "prioridade": "ALTA",
    "status": "RESOLVIDO"
  },
  {
    "id": 9,
    "titulo": "Monitor piscando",
    "solicitante": "Isabela Dias",
    "setor": "Financeiro",
    "prioridade": "MEDIA",
    "status": "EM_ANDAMENTO"
  },
  {
    "id": 10,
    "titulo": "Solicitar acesso à pasta compartilhada",
    "solicitante": "João Pedro",
    "setor": "Recursos Humanos",
    "prioridade": "BAIXA",
    "status": "ABERTO"
  }
]
```

Explicação: Após excluir o registro temporário, os dez chamados originais permanecem com os mesmos IDs e dados.

## 25. Persistência: mesma listagem após encerrar e reiniciar a API

Data: `2026-12-05T11:18:02.664141-03:00`.

Requisição: `GET http://localhost:8080/chamados`.

Resposta: **HTTP 200**.

```json
[
  {
    "id": 1,
    "titulo": "Computador não liga",
    "solicitante": "Ana Souza",
    "setor": "Financeiro",
    "prioridade": "ALTA",
    "status": "ABERTO"
  },
  {
    "id": 2,
    "titulo": "Impressora sem conexão",
    "solicitante": "Bruno Lima",
    "setor": "Recursos Humanos",
    "prioridade": "MEDIA",
    "status": "EM_ANDAMENTO"
  },
  {
    "id": 3,
    "titulo": "Acesso ao sistema bloqueado",
    "solicitante": "Carla Reis",
    "setor": "Financeiro",
    "prioridade": "ALTA",
    "status": "EM_ANDAMENTO"
  },
  {
    "id": 4,
    "titulo": "Instalar editor de texto",
    "solicitante": "Diego Alves",
    "setor": "Marketing",
    "prioridade": "BAIXA",
    "status": "RESOLVIDO"
  },
  {
    "id": 5,
    "titulo": "Rede instável no escritório",
    "solicitante": "Elisa Costa",
    "setor": "Comercial",
    "prioridade": "ALTA",
    "status": "ABERTO"
  },
  {
    "id": 6,
    "titulo": "Configurar e-mail corporativo",
    "solicitante": "Felipe Rocha",
    "setor": "Operações",
    "prioridade": "MEDIA",
    "status": "RESOLVIDO"
  },
  {
    "id": 7,
    "titulo": "Teclado com teclas defeituosas",
    "solicitante": "Giovana Melo",
    "setor": "Marketing",
    "prioridade": "BAIXA",
    "status": "ABERTO"
  },
  {
    "id": 8,
    "titulo": "VPN não conecta",
    "solicitante": "Heitor Nunes",
    "setor": "Tecnologia",
    "prioridade": "ALTA",
    "status": "RESOLVIDO"
  },
  {
    "id": 9,
    "titulo": "Monitor piscando",
    "solicitante": "Isabela Dias",
    "setor": "Financeiro",
    "prioridade": "MEDIA",
    "status": "EM_ANDAMENTO"
  },
  {
    "id": 10,
    "titulo": "Solicitar acesso à pasta compartilhada",
    "solicitante": "João Pedro",
    "setor": "Recursos Humanos",
    "prioridade": "BAIXA",
    "status": "ABERTO"
  }
]
```

Explicação: A API foi encerrada e iniciada novamente, mantendo o PostgreSQL em execução. A resposta preserva os dez chamados com os mesmos IDs e dados, demonstrando a persistência.

## 26. POST com título em branco

Data: `2026-12-05T11:40:11.792879-03:00`.

Requisição: `POST http://localhost:8080/chamados`.

Corpo enviado (`Content-Type: application/json`):

```json
{
  "titulo": "",
  "solicitante": "Teste local",
  "setor": "Laboratório",
  "prioridade": "MEDIA",
  "status": "ABERTO"
}
```

Resposta: **HTTP 400**.

```json
{
  "erro": "titulo: não deve estar em branco"
}
```

Explicação: O título em branco viola a validação do DTO de entrada. A API retorna HTTP 400 com o campo inválido, sem cadastrar o chamado.

## 27. PUT com setor em branco

Data: `2026-12-05T11:40:11.795803-03:00`.

Requisição: `PUT http://localhost:8080/chamados/1`.

Corpo enviado (`Content-Type: application/json`):

```json
{
  "titulo": "Teste de validação",
  "solicitante": "Teste local",
  "setor": "",
  "prioridade": "MEDIA",
  "status": "ABERTO"
}
```

Resposta: **HTTP 400**.

```json
{
  "erro": "setor: não deve estar em branco"
}
```

Explicação: O setor em branco viola a validação do DTO de entrada. A API retorna HTTP 400 e mantém os dados do chamado existente.

## 28. Prioridade desconhecida no JSON

Data: `2026-12-05T11:40:11.806699-03:00`.

Requisição: `POST http://localhost:8080/chamados`.

Corpo enviado (`Content-Type: application/json`):

```json
{
  "titulo": "Teste de validação",
  "solicitante": "Teste local",
  "setor": "Laboratório",
  "prioridade": "URGENTE",
  "status": "ABERTO"
}
```

Resposta: **HTTP 400**.

```json
{
  "timestamp": "2026-12-05T14:40:11.804Z",
  "status": 400,
  "error": "Bad Request",
  "path": "/chamados"
}
```

Explicação: A prioridade URGENTE não existe no enum. O Spring rejeita o JSON durante a conversão do corpo e retorna HTTP 400 antes de executar o cadastro.

Título, solicitante e setor não podem ficar em branco e têm limites de 200, 120 e 100 caracteres, respectivamente. Prioridade e status são obrigatórios. As falhas de validação do DTO retornam o campo `erro`; uma prioridade desconhecida no JSON é rejeitada pelo Spring durante a conversão do corpo, antes da validação do DTO.

Os testes acima não alteraram os chamados cadastrados.

## Gravação da demonstração e roteiro de persistência

Na [gravação da demonstração](videos/persistencia-postgresql.mov), o `POST /chamados` recebe HTTP 201 por volta de 00:24. A aplicação é encerrada por volta de 00:49 e iniciada novamente. Aos 01:24, o `GET /chamados/15` retorna HTTP 200 com o mesmo JSON recebido no cadastro.

```json
{
  "id": 15,
  "titulo": "PC não liga",
  "solicitante": "Douglas Aleixo",
  "setor": "Tecnologia",
  "prioridade": "BAIXA",
  "status": "ABERTO"
}
```

### Como repetir na versão atual

Execute o POST abaixo em um terminal separado do processo Spring Boot. O HTTP esperado é 201. O comando salva o JSON e exibe o código HTTP e o registro criado. Os comandos usam `jq` para ler o ID retornado e comparar os dois JSONs.

```bash
api=http://localhost:8080
evidencia=$(mktemp -d)

curl --fail-with-body -sS -o "$evidencia/antes.json" -w 'HTTP %{http_code}\n' \
  -X POST "$api/chamados" \
  -H 'Content-Type: application/json' \
  --data '{"titulo":"Persistência após reinício","solicitante":"Demonstração","setor":"Laboratório","prioridade":"MEDIA","status":"ABERTO"}'
jq . "$evidencia/antes.json"
id=$(jq -er '.id' "$evidencia/antes.json")
```

Pare o Spring Boot e inicie-o novamente com `./mvnw spring-boot:run`, mantendo o PostgreSQL em execução. Quando a API voltar, execute no mesmo terminal que fez o POST. O GET deve retornar HTTP 200 com o mesmo ID e os mesmos dados. O `diff` fica sem saída quando os JSONs são iguais.

```bash
curl --fail-with-body -sS -o "$evidencia/depois.json" -w 'HTTP %{http_code}\n' \
  "$api/chamados/$id"
jq . "$evidencia/depois.json"
diff -u <(jq -S . "$evidencia/antes.json") <(jq -S . "$evidencia/depois.json")
```
