package org.example;

import org.example.adapters.config.AwsConfig;
import org.example.adapters.in.SqsPedidoListener;
import org.example.adapters.out.DynamoDbPedidoRepository;
import org.example.application.PedidoService;
import io.github.cdimascio.dotenv.Dotenv;

public class Main {
    public static void main(String[] args) {

        var dotenv = Dotenv.load();

        var dynamoDbClient = AwsConfig.dynamoDbClient();
        var sqsClient = AwsConfig.sqsClient();
        String tableName = dotenv.get("AWS_DYNAMODB_TABLE_NAME");
        String queueUrl = dotenv.get("AWS_SQS_QUEUE_URL");

        var pedidoRepository = new DynamoDbPedidoRepository(dynamoDbClient, tableName);
        var pedidoService = new PedidoService(pedidoRepository);
        var sqsListener = new SqsPedidoListener(sqsClient, pedidoService, queueUrl);

        sqsListener.startListening();
    }
}