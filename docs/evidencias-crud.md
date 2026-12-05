# Evidências do Trabalho 02

Execução real em 29/11/2026 com PostgreSQL e API na porta 18080. Foi criado e excluído somente o chamado temporário do teste.

## 1. GET /chamados

Requisição:

```json
{
  "method": "GET",
  "url": "http://localhost:18080/chamados"
}
```

Resposta HTTP 200:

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
  },
  {
    "id": 11,
    "titulo": "Verificação de persistência",
    "solicitante": "Aluno",
    "setor": "Laboratório",
    "prioridade": "MEDIA",
    "status": "ABERTO"
  }
]
```

Quantidade inicial usada para conferir que o PUT não cria outro registro.

## 2. POST /chamados

Requisição:

```json
{
  "method": "POST",
  "url": "http://localhost:18080/chamados",
  "headers": {
    "Content-Type": "application/json"
  },
  "body": {
    "titulo": "Impressora de teste CRUD",
    "solicitante": "Teste CRUD",
    "setor": "Laboratório",
    "prioridade": "MEDIA",
    "status": "ABERTO"
  }
}
```

Resposta HTTP 201:

```json
{
  "id": 12,
  "titulo": "Impressora de teste CRUD",
  "solicitante": "Teste CRUD",
  "setor": "Laboratório",
  "prioridade": "MEDIA",
  "status": "ABERTO"
}
```

Chamado temporário criado para verificar atualização e exclusão.

## 3. PUT /chamados/12

Requisição:

```json
{
  "method": "PUT",
  "url": "http://localhost:18080/chamados/12",
  "headers": {
    "Content-Type": "application/json"
  },
  "body": {
    "titulo": "Impressora reparada",
    "solicitante": "Responsável atualizado",
    "setor": "Tecnologia",
    "prioridade": "BAIXA",
    "status": "RESOLVIDO"
  }
}
```

Resposta HTTP 200:

```json
{
  "id": 12,
  "titulo": "Impressora reparada",
  "solicitante": "Responsável atualizado",
  "setor": "Tecnologia",
  "prioridade": "BAIXA",
  "status": "RESOLVIDO"
}
```

Atualiza todos os campos e preserva o ID gerado no cadastro.

## 4. GET /chamados/12

Requisição:

```json
{
  "method": "GET",
  "url": "http://localhost:18080/chamados/12"
}
```

Resposta HTTP 200:

```json
{
  "id": 12,
  "titulo": "Impressora reparada",
  "solicitante": "Responsável atualizado",
  "setor": "Tecnologia",
  "prioridade": "BAIXA",
  "status": "RESOLVIDO"
}
```

Consulta confirma os novos dados gravados no PostgreSQL.

## 5. GET /chamados

Requisição:

```json
{
  "method": "GET",
  "url": "http://localhost:18080/chamados"
}
```

Resposta HTTP 200:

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
  },
  {
    "id": 11,
    "titulo": "Verificação de persistência",
    "solicitante": "Aluno",
    "setor": "Laboratório",
    "prioridade": "MEDIA",
    "status": "ABERTO"
  },
  {
    "id": 12,
    "titulo": "Impressora reparada",
    "solicitante": "Responsável atualizado",
    "setor": "Tecnologia",
    "prioridade": "BAIXA",
    "status": "RESOLVIDO"
  }
]
```

O total aumentou apenas pelo POST; o PUT não gerou registro adicional.

## 6. PUT /chamados/999999999

Requisição:

```json
{
  "method": "PUT",
  "url": "http://localhost:18080/chamados/999999999",
  "headers": {
    "Content-Type": "application/json"
  },
  "body": {
    "titulo": "Impressora reparada",
    "solicitante": "Responsável atualizado",
    "setor": "Tecnologia",
    "prioridade": "BAIXA",
    "status": "RESOLVIDO"
  }
}
```

Resposta HTTP 404:

```json
{
  "erro": "Chamado não encontrado"
}
```

Atualizar ID inexistente retorna 404, sem cadastrar outro chamado.

## 7. DELETE /chamados/12

Requisição:

```json
{
  "method": "DELETE",
  "url": "http://localhost:18080/chamados/12"
}
```

Resposta HTTP 204:

Sem corpo.

O chamado criado pelo teste foi removido; resposta 204 não tem corpo.

## 8. GET /chamados/12

Requisição:

```json
{
  "method": "GET",
  "url": "http://localhost:18080/chamados/12"
}
```

Resposta HTTP 404:

```json
{
  "erro": "Chamado não encontrado"
}
```

Consulta após exclusão confirma que o chamado não existe mais.

## 9. DELETE /chamados/12

Requisição:

```json
{
  "method": "DELETE",
  "url": "http://localhost:18080/chamados/12"
}
```

Resposta HTTP 404:

```json
{
  "erro": "Chamado não encontrado"
}
```

Repetir a exclusão retorna 404.

## 10. DELETE /chamados/999999999

Requisição:

```json
{
  "method": "DELETE",
  "url": "http://localhost:18080/chamados/999999999"
}
```

Resposta HTTP 404:

```json
{
  "erro": "Chamado não encontrado"
}
```

Excluir ID inexistente retorna 404.

## 11. GET /chamados

Requisição:

```json
{
  "method": "GET",
  "url": "http://localhost:18080/chamados"
}
```

Resposta HTTP 200:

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
  },
  {
    "id": 11,
    "titulo": "Verificação de persistência",
    "solicitante": "Aluno",
    "setor": "Laboratório",
    "prioridade": "MEDIA",
    "status": "ABERTO"
  }
]
```

Os registros anteriores ao teste continuam presentes e inalterados.

## Consultas complementares

Para repetir a demonstração, inicie a API conforme o README com um banco de teste vazio. O bloco abaixo cadastra pelo POST os primeiros dez chamados da listagem registrada acima. Execute uma vez, na raiz do repositório, antes do teste de persistência. O `jq` remove os IDs históricos para que o servidor gere os novos identificadores.

```bash
api=http://localhost:8080

(
  set -e -o pipefail
  awk '/^Resposta HTTP 200:/{resposta=1} resposta && /^```json$/{json=1; next} json && /^```$/{exit} json' \
    docs/evidencias-crud.md \
    | jq -c '.[0:10][] | del(.id)' \
    | while IFS= read -r chamado; do
        curl --fail-with-body -sS -w '\nHTTP %{http_code}\n' \
          -H 'Content-Type: application/json' --data "$chamado" "$api/chamados"
      done
)
```

Confirme os dez retornos HTTP 201. Em seguida, execute as cinco consultas e registre o código HTTP e o JSON exibidos pelo `curl -i`.

```bash
api=http://localhost:8080

curl -i "$api/chamados/setor?nome=fInAnCeIrO"
curl -i "$api/chamados/prioridade?nivel=alta"
curl -i "$api/chamados/busca?texto=IMPRESSORA"
curl -i "$api/chamados/criticos"
curl -i "$api/chamados/resumo"
```

| Requisição | HTTP esperado | Resultado esperado com os dez chamados |
| --- | --- | --- |
| `GET /chamados/setor?nome=fInAnCeIrO` | 200 | Financeiro retorna os chamados de Ana Souza, Carla Reis e Isabela Dias. |
| `GET /chamados/prioridade?nivel=alta` | 200 | A lista contém Ana Souza, Carla Reis, Elisa Costa e Heitor Nunes, cujo chamado já está resolvido. |
| `GET /chamados/busca?texto=IMPRESSORA` | 200 | A lista contém o chamado “Impressora sem conexão”, de Bruno Lima. |
| `GET /chamados/criticos` | 200 | A lista contém Ana Souza, Carla Reis e Elisa Costa. O chamado resolvido de Heitor Nunes fica fora. |
| `GET /chamados/resumo` | 200 | `{"abertos":4,"emAndamento":3,"resolvidos":3,"total":10}` |

## Persistência após reiniciar a API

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
