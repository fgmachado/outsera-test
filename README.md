# Outsera Test

## Instruções para execução

Para executar, basta importar o projeto no IntelliJ e executar a classe `OutseraTestApplication`.

A aplicação será executada na porta padrão `8080`.

## Dados da aplicação

Os dados da aplicação estão armazenados no arquivo `src/main/resources/files/movielist.csv`.

No startup da aplicação (evento `ApplicationReadyEvent`). os dados são automaticamente carregados para um banco de dados
H2.

## Swagger

O Swagger pode ser acessado na url http://localhost:8080/swagger-ui.html