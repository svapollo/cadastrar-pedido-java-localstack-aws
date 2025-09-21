## 📜 Descrição
Este projeto demonstra como configurar e utilizar o LocalStack para simular serviços da AWS, especificamente o SQS (Simple Queue Service) e o DynamoDB.
O LocalStack permite que você execute serviços da AWS localmente, facilitando o desenvolvimento e testes sem a necessidade de uma conta AWS real.


## 🎯 Objetivo
Projeto criado durante o meu periodo como Mentor Voluntário no [Campinho Digital](https://www.campinhodigital.org/), com o objetivo de demonstrar como utilizar o LocalStack para simular serviços da AWS em um ambiente local.


## 🚀 **Como executar com o LocalStack**

1. **Compile e inicie a aplicação Java**:
    - Execute o comando: `mvn clean install`
    - Após a compilação, inicie a aplicação com o comando: `mvn spring-boot:run`
2. **Suba o LocalStack**:
    - Navegue até a pasta **localstack** e execute o comando:
      `docker-compose up -d`
3. **Configuração automática**:
    - O LocalStack será iniciado e configurado automaticamente com os serviços **SQS** e **DynamoDB**.
    - O script `.sh` localizado na pasta **localstack** será executado automaticamente.
4. **Verifique os serviços**:
    - Para listar as filas do **SQS** criadas, use o comando:
      ```bash
      aws --endpoint-url=http://localhost:4566 --region sa-east-1 sqs list-queues
      ```
    - Para ler os dados na tabela do **DynamoDB**, use o comando:
      ```bash
      aws --endpoint-url=http://localhost:4566 --region sa-east-1 dynamodb scan --table-name pedidos-table
      ```

## 🛠️ Tecnologias Utilizadas
- Java
- Maven
- LocalStack
- Docker
- AWS CLI
- DynamoDB
- SQS
- Spring Boot


## 📈 Evoluções e Melhorias Futuras
- [ ] Implementar testes automatizados
- [ ] Preparar aplicação pra Deploy (AWS EKS, AWS ECS, GitHub Actions, etc.)
- [ ] Adicionar observabilidade (Datadog, etc.)


## 📚 Referências
- [Documentação do LocalStack](https://docs.localstack.cloud/aws/getting-started/)
- [AWS CLI Command Reference](https://aws.amazon.com/pt/cli/)
