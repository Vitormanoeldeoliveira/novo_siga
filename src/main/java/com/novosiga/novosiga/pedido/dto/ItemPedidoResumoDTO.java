package com.novosiga.novosiga.pedido.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ItemPedidoResumoDTO {

    private Integer idPedido;
    private String descricaoProduto;
    private Integer quantidade;
    private Double preco;
    private Double subtotal;
}
