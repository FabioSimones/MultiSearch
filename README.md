# 🔎 MultiSearch - Full Stack Challenge

> Ferramenta de busca inteligente para múltiplas entidades de um sistema ERP.

---

## 👨‍💻 Autor

**Fábio Simones**  
💡 Desenvolvedor Full Stack  
🚀 Foco em Java + Angular

---

## 📌 Visão Geral

O projeto MultiSearch consiste em uma aplicação Full Stack capaz de realizar buscas em diferentes fontes de dados de um sistema ERP, retornando resultados agrupados por tipo de entidade.

A aplicação permite que o usuário:

- Realize buscas por texto livre
- Visualize resultados organizados por categoria
- Receba feedback visual durante a busca
- Identifique falhas na comunicação com a API

---

## 🧠 Tecnologias Utilizadas

### 🔹 Backend
- Java 21
- Spring Boot
- Spring Web (REST API)
- Jackson (JSON)
- Lombok
- Maven

### 🔹 Frontend
- Angular (Standalone Components)
- TypeScript
- HTML5 / CSS3
- Bootstrap
- Bootstrap Icons

---

## 🏗️ Arquitetura

### Backend (camadas)
- controller → entrada da requisição
- service → lógica de busca
- repository → leitura dos dados (JSON)
- model → representação dos dados
- dto → resposta da API
- util → funções auxiliares

````bash
src/
└── backend/
   └── multisearch-api/
       ├── controller/
       ├── service/
       ├── dto/
       ├── model/
       ├── repository/
       └── resources/data/
           ├── materials.json
           ├── sales_orders.json
           ├── purchase_orders.json
           ├── equipments.json
           └── workforce.json
````

---

### Frontend (estrutura)
````bash
src/
└── app/
├── components/
│ ├── search-page/
│ └── result-group/
├── services/
├── models/
├── app.ts
├── app.html
└── app.css
````

---

## 📂 Fonte de Dados

O projeto não utiliza banco de dados.
Os dados são carregados a partir de arquivos JSON:
````bash
src/main/resources/data/
````

---

Arquivos:
- materials.json
- sales_orders.json
- purchase_orders.json
- equipments.json
- workforce.json

---

## 🔍 Funcionamento da Busca

A busca é realizada em memória:

1. Recebe o termo via API
2. Normaliza o texto (case insensitive + sem acentos)
3. Lê os arquivos JSON
4. Filtra os dados
5. Converte para DTO
6. Agrupa por tipo
7. Retorna resposta estruturada

---

## 🧠 Normalização de Texto

A busca ignora:

- Maiúsculas/minúsculas
- Acentuação
- Variações simples de escrita

Exemplo:
- "Mesa", "mesa", "MÉSA" → mesmo resultado


---

## 📡 API

### Endpoint
````bash
GET /api/search?term={texto}
````

### Exemplos

````bash
/api/search?term=mesa
/api/search?term=cliente
/api/search?term=MR2X1
````

### Comportamento especial
````bash
/api/search
/api/search?term=
````

👉 Retorna TODOS os registros

---

## 📦 Estrutura de Resposta

```json
{
  "term": "mesa",
  "total": 14,
  "groups": [
    {
      "type": "SALES_ORDER",
      "label": "Pedidos de Venda",
      "count": 5,
      "items": [
        {
          "id": "20450",
          "title": "Mesa Retangular 2m x 1m",
          "description": "Qtd: 20 pç"
        }
      ]
    }
  ]
}
```

---

## 🎨 Interface (Frontend)

- Layout fiel ao modelo proposto
- Resultados agrupados
- Quantidade alinhada à direita
- Grupos vazios exibidos corretamente

---
## ⚠️ Tratamento de Erros

Implementado no frontend:

- Toast no canto superior direito
- Fechamento manual (X)
- Fechamento automático (5s)

Exemplo:

```bash
Servidor indisponível. Verifique se a API está rodando.
```

---

## 🔍 Experiência do Usuário (UX)
- Feedback "Buscando..."
- Atualização imediata da tela
- Interface limpa e organizada
- Busca case insensitive

---

## ▶️ Como Executar
### 🔹 Backend
````bash
mvn spring-boot:run
````

### 🔹 Frontend
````bash
npm install
ng serve
````

Acesse: 

````bash
http://localhost:4200
````

### 🔗 Integração
O frontend consome a API:

````bash
http://localhost:8080/api/search
````

---

## 🧩 Decisões Técnicas

- Uso de JSON (escopo do desafio)
- Sem banco de dados (foco na lógica)
- DTO para desacoplamento
- Separação de responsabilidades
- Angular Standalone Components

---

## 🚀 Considerações Finais

Projeto desenvolvido com foco em:

- Boas práticas de arquitetura
- Integração Full Stack
- Experiência do usuário
- Código limpo e organizado
