package br.com.baozistore.model;

// Corpo JSON recebido no POST/PUT de pedido: {"clienteId": 1, "produtoId": 1, "quantidade": 6}
public record PedidoRequest(Long clienteId, Long produtoId, Integer quantidade) {
}
