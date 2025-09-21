package org.example.adapters.out;

import org.example.domain.Pedido;
import org.example.ports.out.PedidoRepository;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;
import software.amazon.awssdk.services.dynamodb.model.PutItemRequest;
import software.amazon.awssdk.services.dynamodb.model.AttributeValue;

import java.util.HashMap;
import java.util.Map;

public class DynamoDbPedidoRepository implements PedidoRepository {
    private final DynamoDbClient dynamoDbClient;
    private final String tableName;

    public DynamoDbPedidoRepository(DynamoDbClient dynamoDbClient, String tableName) {
        this.dynamoDbClient = dynamoDbClient;
        this.tableName = tableName;
    }

    @Override
    public void salvar(Pedido pedido) {
        Map<String, AttributeValue> item = new HashMap<>();
        item.put("id", AttributeValue.builder().s(pedido.getId()).build());
        item.put("descricao", AttributeValue.builder().s(pedido.getDescricao()).build());

        PutItemRequest request = PutItemRequest.builder()
                .tableName(tableName)
                .item(item)
                .build();

        dynamoDbClient.putItem(request);
    }
}