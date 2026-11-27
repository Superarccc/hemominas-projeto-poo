# 2026-vianna-fpoo-projeto-hemominas-group-9

---

# Projeto Hemominas v1.0

Sistema de gestão de doações de sangue desenvolvido em Java Swing com autenticação BCrypt, agendamento de doações, triagem e gamificação com conquistas.

## Aplicação desktop para gerenciar:
- **Doadores**: Agendar doações, consultar histórico, ganhar conquistas (badges)
- **Funcionários**: Triagem de doadores, registro de doações, busca ativa

## 🛠️ Tecnologias

- Java 17 | Maven | SQLite | Swing | BCrypt


### Compilar

```bash
mvn clean package -DskipTests
```

### Executar

```bash
java -jar target/Projeto-Hemominas-1.0-SNAPSHOT.jar
```

### Fazer Login

Ao iniciar a app, aparecerá uma tela de login.

**Credenciais de Teste:**

| Login | Senha | Tipo |
|-------|-------|------|
| `gutin` | `123` | Doador |
| `zezin` | `789` | Doador |
| `anakin` | `456` | Funcionário |

**Como fazer login:**
1. Escolha o perfil (Doador ou Funcionário)
2. Digite o login e senha (conforme tabela acima)
3. Clique em **"ENTRAR"**

**Ou criar novo usuário:**
1. Clique em **"Cadastrar Funcionario"** ou **"Cadastrar Doador"** (No menu bar da tela de funcionário)
2. Preencha dados pessoais
3. Escolha login e senha diferentes
4. Clique em **"Cadastrar"**

## 📁 Estrutura

```
src/main/java/br/vianna/hemominas/
├── view/           (Telas Swing - 4+ classes)
├── controller/     (Lógica de eventos - 7 classes)
├── service/        (Regras de negócio - 10 classes)
├── dao/            (Acesso ao banco - 9 classes)
├── model/          (Entidades + Enums - 13 classes)
├── dto/            (Transfer objects - 1 classe)
└── util/           (Utilitários - 3 classes)

src/main/resources/
├── icons/          (3 imagens: conquista1,2,3.jpg)
└──  database.properties (para configuração do banco)

aiz do Projeto
├── hemominas_schema.sql (Schema banco)
└── pom.xml         (Maven config)

```

## Projeto acadêmico de Programação Orientada a Objetos.

**Status:** COMPLETO E FUNCIONAL (v1.0 - Novembro 2026)
