package com.novosiga.novosiga.pedido.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@AllArgsConstructor
public class PedidoResumoDTO {

    private Integer idPedido;
    private LocalDate dataPedido;
    private String nomeAluno;
    private Long quantidadeItens;
    private Double totalPedido;
}
