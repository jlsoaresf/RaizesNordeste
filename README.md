# raizes-nordeste

## Requisitos

É uma aplicação precisa, para rodar precisa ter a opennjdk25 instalada.

Para rodar o dev mode e compilar precisa do maven

Para rodar a aplicação em dev mode basta usar o comando:

```shell script
mvn quarkus:dev ou ./mvnw quarkus:dev
```


## Compilar e rodar a aplicação

A aplicação pode ser compilada usando o comando:

```shell script
mvn clean package -Dquarkus.package.jar.type=uber-jar ou ./mvnw clean package -Dquarkus.package.jar.type=uber-jar
```

Irá criar o arquivo `raizes-nordeste-1.0.0-SNAPSHOT-runner.jar` na pasta `/target`.

Para executar o jar basta executar o comando `java -jar target/raizes-nordeste-1.0.0-SNAPSHOT-runner.jar` ou simplesmente `java -jar raizes-nordeste-1.0.0-SNAPSHOT-runner.jar` se estiver dentro da pasta /target

Para escolher a porta basta executar `java -Dquarkus.http.port=8080 -jar raizes-nordeste-1.0.0-SNAPSHOT-runner.jar`.

Deixando padrão a aplicação sobe na url http://localhost:8080/


## Banco de dados

O Banco de dados h2 é criado automaticamente no arquivo /data/BancoDados.mv.db


## Acessar Swagger

O Swagger pode ser acessado estando em dev mode no endereço http://localhost:8080/q/swagger-ui/

Ou no arquivo openapi.yaml no repositório
