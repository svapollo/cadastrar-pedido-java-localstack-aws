package org.example.adapters.in;

import org.example.application.PedidoService;
import org.example.domain.Pedido;
import software.amazon.awssdk.services.sqs.SqsClient;
import software.amazon.awssdk.services.sqs.model.Message;
import software.amazon.awssdk.services.sqs.model.ReceiveMessageRequest;
import software.amazon.awssdk.services.sqs.model.DeleteMessageRequest;

import java.util.List;

public class SqsPedidoListener {
    private final SqsClient sqsClient;
    private final PedidoService pedidoService;
    private final String queueUrl;

    public SqsPedidoListener(SqsClient sqsClient, PedidoService pedidoService, String queueUrl) {
        this.sqsClient = sqsClient;
        this.pedidoService = pedidoService;
        this.queueUrl = queueUrl;
    }

    public void startListening() {
        System.out.println("Iniciando o listener do SQS...");
        while (true) {
            try {
                ReceiveMessageRequest request = ReceiveMessageRequest.builder()
                        .queueUrl(queueUrl)
                        .maxNumberOfMessages(10)
                        .waitTimeSeconds(20)
                        .build();

                List<Message> messages = sqsClient.receiveMessage(request).messages();

                for (Message message : messages) {
                    try {
                        String body = message.body();
                        Pedido pedido = parsePedido(body);
                        pedidoService.processarPedido(pedido);

                        DeleteMessageRequest deleteRequest = DeleteMessageRequest.builder()
                                .queueUrl(queueUrl)
                                .receiptHandle(message.receiptHandle())
                                .build();
                        sqsClient.deleteMessage(deleteRequest);
                        System.out.println("Mensagem processada e excluída: " + message.messageId());
                    } catch (Exception e) {
                        System.err.println("Erro ao processar mensagem: " + e.getMessage());
                    }
                }
            } catch (Exception e) {
                System.err.println("Erro ao conectar ao SQS ou processar mensagens: " + e.getMessage());
                try {
                    Thread.sleep(5000);
                } catch (InterruptedException interruptedException) {
                    Thread.currentThread().interrupt();
                    System.err.println("Listener interrompido.");
                    break;
                }
            }
        }
    }

    private Pedido parsePedido(String body) {
        String[] parts = body.split(",");
        return new Pedido(parts[0], parts[1]);
    }
}