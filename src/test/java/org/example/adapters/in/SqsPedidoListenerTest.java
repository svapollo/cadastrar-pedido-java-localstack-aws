package org.example.adapters.in;

import org.example.application.PedidoService;
import org.example.domain.Pedido;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import software.amazon.awssdk.services.sqs.SqsClient;
import software.amazon.awssdk.services.sqs.model.*;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class SqsPedidoListenerTest {

    private SqsClient sqsClient;
    private PedidoService pedidoService;
    private SqsPedidoListener sqsPedidoListener;

    @BeforeEach
    void setUp() {
        sqsClient = mock(SqsClient.class);
        pedidoService = mock(PedidoService.class);
        sqsPedidoListener = new SqsPedidoListener(sqsClient, pedidoService, "test-queue-url");
    }

    @Test
    void testStartListeningProcessesSingleMessage() {

        Message message = Message.builder()
                .body("1,Pedido de teste")
                .receiptHandle("test-receipt-handle")
                .messageId("test-message-id")
                .build();

        ReceiveMessageResponse responseWithMessage = ReceiveMessageResponse.builder()
                .messages(Collections.singletonList(message))
                .build();

        ReceiveMessageResponse emptyResponse = ReceiveMessageResponse.builder()
                .messages(Collections.emptyList())
                .build();

        when(sqsClient.receiveMessage(any(ReceiveMessageRequest.class)))
                .thenReturn(responseWithMessage)
                .thenReturn(emptyResponse);

        DeleteMessageResponse deleteResponse = DeleteMessageResponse.builder().build();
        when(sqsClient.deleteMessage(any(DeleteMessageRequest.class)))
                .thenReturn(deleteResponse);

        Thread listenerThread = new Thread(() -> {
            try {
                sqsPedidoListener.startListening();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        listenerThread.start();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        listenerThread.interrupt();

        ArgumentCaptor<Pedido> pedidoCaptor = ArgumentCaptor.forClass(Pedido.class);
        verify(pedidoService, times(1)).processarPedido(pedidoCaptor.capture());

        Pedido capturedPedido = pedidoCaptor.getValue();
        assertEquals("1", capturedPedido.getId());
        assertEquals("Pedido de teste", capturedPedido.getDescricao());

        verify(sqsClient, times(1)).deleteMessage(any(DeleteMessageRequest.class));
    }
}