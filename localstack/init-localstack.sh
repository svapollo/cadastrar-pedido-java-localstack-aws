#!/bin/bash

# Cria a tabela DynamoDB
awslocal dynamodb create-table \
    --table-name pedidos-table \
    --attribute-definitions AttributeName=id,AttributeType=S \
    --key-schema AttributeName=id,KeyType=HASH \
    --provisioned-throughput ReadCapacityUnits=5,WriteCapacityUnits=5\
    --region sa-east-1

# Cria a fila SQS
awslocal sqs create-queue --queue-name pedidos-queue --region sa-east-1

# Envia uma mensagem para a fila SQS
awslocal sqs send-message \
    --queue-url http://localhost:4566/000000000000/pedidos-queue \
    --message-body "123,Pedido de exemplo" \
    --region sa-east-1