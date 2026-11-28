package com.novosiga.novosiga.pedido.repository;

import java.time.LocalDate;
import java.util.List;

import com.novosiga.novosiga.pedido.dto.PedidoResumoDTO;

public interface PedidoRepositoryCustom {

    List<PedidoResumoDTO> buscar(String q, LocalDate de, LocalDate ate, String sort, String dir);
}
