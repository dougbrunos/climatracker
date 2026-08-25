# ClimaTracker

Aplicação Java para consulta e armazenamento de informações climáticas de cidades.

O ClimaTracker permite consultar as condições climáticas de uma cidade informando seu nome e UF, além de armazenar as consultas realizadas em um banco de dados MySQL para posterior consulta do histórico.

## Funcionalidades

- Consulta das condições climáticas de uma cidade.
- Exibição da temperatura atual.
- Exibição da umidade.
- Exibição da descrição das condições climáticas.
- Persistência das consultas realizadas no MySQL.
- Consulta do histórico de registros climáticos.
- Cadastro e relacionamento de cidades com seus registros climáticos.
- Armazenamento da data e hora de cada consulta.

A aplicação possui uma interface de linha de comando com as seguintes opções:

```text
-- Menu --

1 - Consultar clima
2 - Ver histórico
3 - Sair
```

Tecnologias utilizadas

- Java 21
- Maven
- MySQL
- JDBC
- Jackson
- Jackson Datatype JSR310

As dependências e versões utilizadas estão definidas no pom.xml.

## Estrutura

A organização separa responsabilidades entre configuração do banco, acesso a dados, modelos de domínio e serviço responsável pela consulta da API.
Banco de dados

O projeto utiliza MySQL e possui um script tables.sql para criação das tabelas necessárias.
Modelo de dados

A aplicação possui duas tabelas principais:
cidades (Armazena as cidades utilizadas nas consultas)
```
Campo	Tipo	Descrição
id	INT	Identificador da cidade
nome	VARCHAR(50)	Nome da cidade
```

historico_clima (Armazena o histórico das consultas climáticas)
```
Campo	Tipo	Descrição
id	INT	Identificador do registro
temperatura	DECIMAL	Temperatura registrada
umidade	INT	Umidade registrada
descricao_clima	VARCHAR(255)	Descrição das condições climáticas
data_consulta	DATETIME	Data e hora da consulta
cidade_id	INT	Referência para a cidade
```

A relação entre historico_clima.cidade_id e cidades.id é definida por uma chave estrangeira.
Como executar

#Pré-requisitos
```
Java 21 ou superior
Maven
MySQL
Git
```

## Utilização

Clone o repositório
```
git clone https://github.com/dougbrunos/climatracker.git
cd climatracker
```

No MySQL, crie o banco utilizado pela aplicação:
```
CREATE DATABASE climatracker;
```
Em seguida, execute o script de criação das tabelas:
```
mysql -u root -p climatracker < tables.sql
```

Ou execute o conteúdo de tables.sql diretamente através do seu cliente MySQL.

A conexão com o banco está configurada em:
```
src/main/java/com/github/dougbrunos/config/DatabaseConfig.java
```
A configuração atual do projeto utiliza:

- Host: localhost
- Porta: 3306
- Banco: climatracker
- Usuário: root
- Senha: admin

Antes de executar a aplicação, altere esses valores de acordo com o seu ambiente.

*Importante: para ambientes de produção, recomenda-se não manter usuário e senha diretamente no código-fonte. Prefira variáveis de ambiente ou outro mecanismo seguro de configuração.*

Crie e adicione sua chave de API da https://hgbrasil.com em ApiService em:
```
String chaveApi = "chave";
```

Compile o projeto
```
mvn clean compile
```
Execute a aplicação

A classe principal da aplicação é:

com.github.dougbrunos.Main

Você pode executá-la através da sua IDE ou utilizando Java/Maven.