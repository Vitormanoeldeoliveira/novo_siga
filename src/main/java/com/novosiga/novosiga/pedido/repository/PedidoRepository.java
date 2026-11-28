package com.novosiga.novosiga.pedido.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.novosiga.novosiga.pedido.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Integer>, PedidoRepositoryCustom {
}
