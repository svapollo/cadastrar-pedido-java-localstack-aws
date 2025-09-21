package org.example.ports.in;

import org.example.domain.Pedido;

public interface PedidoUseCase {
    void processarPedido(Pedido pedido);
}