# JakartaIntegration

Projeto de desenvolvimento API REST utilizando Jakarta REST (JAX-RS) para integrar uma aplicação Java a uma API externa de atividades. O projeto consulta a Bored API (https://bored-api.appbrewery.com/) que disponibiliza atividades aleatórias, consultas filtradas e busca por chave.

## Contexto

A camada REST recebe as requisições, valida os parâmetros e delega as chamadas HTTP para a classe `ApiExterna`.

As respostas são produzidas em JSON usando Jersey e Jackson. Os erros são tratados conforme a origem:

- `400 Bad Request`: parâmetros inválidos ou chave vazia;
- código retornado pela API externa: falha na chamada ao serviço de atividades;
- `500 Internal Server Error`: erro inesperado durante o processamento.

## Tecnologias

- Java 24;
- Jakarta REST 3.1;
- Jersey 3.1.11;
- Jackson para serialização e desserialização JSON;
- Maven;
- Apache Tomcat.

## Estrutura principal

```text
src/main/java/
├── config/       # Configuração da aplicação REST
├── exceptions/   # Exceções de validação e integração
├── externo/      # Cliente HTTP e modelos da API externa
└── resources/    # Endpoints REST

src/main/webapp/  # Conteúdo web estático
```

## Pré-requisitos

- JDK 24 configurado no `PATH`;
- Maven instalado e disponível no `PATH`;
- Apache Tomcat configurado para executar aplicações Jakarta;
- acesso à internet para consultar a Bored API.

Confira as versões instaladas:

```bash
java -version
mvn -version
```

## Clonando o projeto

Clone o repositório:

```bash
git clone https://github.com/pedro-cerger-bueno/JakartaIntegration.git
```

Entre no diretório criado:

```bash
cd JakartaIntegration
```

## Importando o projeto no Eclipse

Como o projeto utiliza Maven, ele deve ser importado como um projeto Maven existente.

No Eclipse:

```text
File
→ Import...
→ Maven
→ Existing Maven Projects
```

Em **Root Directory**, selecione a pasta `JakartaIntegration` criada pelo `git clone`.

O Eclipse deverá identificar automaticamente o arquivo:

```text
pom.xml
```

Selecione o projeto encontrado e clique em **Finish**.

Caso seja necessário atualizar as dependências Maven:

```text
Botão direito no projeto
→ Maven
→ Update Project...
```

Ou utilize:

```text
Alt + F5
```

## Configurando a JDK no Eclipse

Confira se o projeto está utilizando a JDK correta:

```text
Botão direito no projeto
→ Properties
→ Java Build Path
→ Libraries
```

A biblioteca configurada deve utilizar a JDK 24.

Caso seja necessário adicionar a JDK:

```text
Window
→ Preferences
→ Java
→ Installed JREs
→ Add...
→ Standard VM
```

Selecione o diretório da JDK 24.

Depois, no projeto:

```text
Properties
→ Java Build Path
→ Libraries
→ Add Library...
→ JRE System Library
→ Alternate JRE
→ JDK 24
```

## Configurando o Apache Tomcat no Eclipse

Abra a visualização de servidores:

```text
Window
→ Show View
→ Servers
```

Na aba **Servers**, selecione:

```text
New
→ Server
```

Escolha a versão do Apache Tomcat instalada, por exemplo:

```text
Apache
→ Tomcat v10.1 Server
```

Em **Tomcat installation directory**, selecione a pasta onde o Tomcat está instalado.

Exemplo:

```text
C:\apache-tomcat-10.1.x
```

Avance para a próxima etapa e adicione o projeto `JakartaIntegration` à lista de aplicações configuradas no servidor.

Finalize em **Finish**.

### Configuração das portas

Dê dois cliques sobre o servidor criado na aba **Servers**.

Na seção **Ports**, confira se as portas necessárias estão configuradas corretamente. 
Uma configuração comum é:

```text
Tomcat admin port: 8005
HTTP/1.1: 8080
```

Salve a configuração com:

```text
Ctrl + S
```

### Executando a aplicação

Para iniciar pelo projeto:

```text
Botão direito no projeto
→ Run As
→ Run on Server
```

Selecione o Tomcat configurado.

Também é possível iniciar diretamente pela aba **Servers**:

```text
Botão direito no Tomcat
→ Start
```


## Endpoints

Considere a seguinte base:

```text
http://localhost:8080/api/bored
```

### Atividade aleatória

```http
GET /atividades-aleatorias
```

Retorna uma atividade aleatória.

### Listar atividades

```http
GET /atividades
GET /atividades?atividade=education
GET /atividades?pessoas=2
GET /atividades?atividade=social&pessoas=2
```

Parâmetros opcionais:

- `atividade`: `education`, `recreational`, `social`, `charity`, `cooking`, `relaxation`, `busywork`, `diy` ou `music`;
- `pessoas`: `1`, `2`, `3`, `4`, `5`, `6` ou `8`.

### Buscar atividade por chave

```http
GET /atividades/{chave}
```

Exemplo:

```http
GET /atividades/3943506
```

## Exemplo de resposta

```json
{
	"activity": "Learn how to write with your nondominant hand",
	"availability": 0.9,
	"type": "education",
	"participants": 1,
	"price": 0.0,
	"accessibility": "Minor challenge",
	"duration": "minutes",
	"kidFriendly": true,
	"link": "",
	"key": "3943506"
}
```

## Observações

- A aplicação não possui banco de dados; os dados são obtidos em tempo de requisição na Bored API.
- O funcionamento dos endpoints depende da disponibilidade da API externa.
