package org.example.ports.out;

import org.example.domain.Pedido;

public interface PedidoRepository {
    void salvar(Pedido pedido);
}