# Outsera Test

## Pré-requisitos para execução:

1. Possuir o JDK 21 ou superior instalado;
2. Possuir o Gradle instalado;

## Instruções para execução

1. Em um terminal, navegue até o diretório onde está o código da aplicação;
2. Execute o comando `./gradlew clean build` compilar a aplicação e gerar o arquivo `.jar`;
3. Execute o comando `java -jar .\build\libs\outsera-test-1.0.0.jar`

Após a execução destes comandos, a aplicação irá executar, inicializar o banco de dados e expor o Swagger,
contendo a documentação do endpoint disponível.

A porta que está sendo executada a aplicação é a padrão `8080`.

O Swagger pode ser acessado na url http://localhost:8080/swagger-ui.html

Outra opção é executar a classe `OutseraTestApplication` em uma IDE.

## Dados da aplicação

Os dados da aplicação estão armazenados no arquivo `src/main/resources/files/movielist.csv`.

No startup da aplicação (evento `ApplicationReadyEvent`). os dados são automaticamente carregados para um banco de dados
H2.

## Instruções para parar a aplicação

No mesmo terminal onde foi executado o comando para inicializar a aplicação, pressione `CTRL+c`.

Ao fazer isso, a aplicação iniciar o graceful shutdown.
Caso deseje forçar o encerramento, basta pressionar novamente `CTRL+c`.