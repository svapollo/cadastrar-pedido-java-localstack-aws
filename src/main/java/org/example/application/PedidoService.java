package org.example.application;

import org.example.domain.Pedido;
import org.example.ports.in.PedidoUseCase;
import org.example.ports.out.PedidoRepository;

public class PedidoService implements PedidoUseCase {
    private final PedidoRepository pedidoRepository;

    public PedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    @Override
    public void processarPedido(Pedido pedido) {
        pedidoRepository.salvar(pedido);
    }
}