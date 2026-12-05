# Indica AI

Projeto Java com Maven, PostgreSQL e Docker.

## Requisitos

- Docker com Docker Compose
- JDK 17 ou superior
- IntelliJ IDEA

## Estrutura

```text
ADS_2/
├── docker-compose.yml
├── sql/
│   └── 01-schema.sql
├── pom.xml
└── src/
```

## 1. Iniciar o banco de dados

No terminal, entre na pasta `ADS_2`, onde está o `docker-compose.yml`, e execute:

```bash
docker compose up -d
```

Confira se o PostgreSQL iniciou:

```bash
docker compose ps
```

O script `sql/01-schema.sql` é executado automaticamente na primeira criação do volume do banco.

## 2. Executar o projeto

1. Abra a pasta `ADS_2` no IntelliJ IDEA.
2. Aguarde o IntelliJ importar as dependências do Maven.
3. Confira se o projeto está usando o JDK 17.
4. Execute a classe `com.pi.Main`.

O projeto se conecta ao PostgreSQL em `localhost:5432`, usando estas configurações padrão:

| Configuração | Valor |
|---|---|
| Banco | `indica_ai` |
| Usuário | `indica_app` |
| Senha | `indica_dev` |
| Porta | `5432` |

## 3. Parar o banco

Para parar o container sem apagar os dados:

```bash
docker compose down
```

Para iniciar novamente, use `docker compose up -d`.

> **Atenção:** `docker compose down -v` também remove o volume e apaga os dados do banco. O script SQL será executado novamente na próxima inicialização com um volume vazio.