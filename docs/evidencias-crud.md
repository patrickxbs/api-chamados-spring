# Evidências de atualização e exclusão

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
