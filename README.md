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
mvn clean package ou ./mvnw clean package
```

Irá criar o arquivo `quarkus-run.jar` na pasta `target/quarkus-app/`.
O jar criado tem depensencias na pasta `/quarkus-app/lib/` portanto se for mover de lugar é necessário copiar com toda a pasta `/quarkus-app`.

Para executar o jar basta executar o comando `java -jar target/quarkus-app/quarkus-run.jar` ou simplesmente `java -jar quarkus-run.jar` se estiver dentro da pasta /quarkus-app

Para escolher a porta basta executar `java -Dquarkus.http.port=8080 -jar quarkus-run.jar`.

Deixando padrão a aplicação sobe na url http://localhost:8080/


## Banco de dados

O Banco de dados h2 é criado automaticamente no arquivo /data/BancoDados.mv.db


## Acessar Swagger

O Swagger pode ser acessado estando em dev mode no endereço http://localhost:8080/q/swagger-ui/

Ou no arquivo openapi.yaml no repositório
