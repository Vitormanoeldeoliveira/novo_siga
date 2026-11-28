package com.novosiga.novosiga.itemdopedido.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.novosiga.novosiga.itemdopedido.model.ItemDoPedido;
import com.novosiga.novosiga.pedido.dto.ItemPedidoResumoDTO;

public interface ItemPedidoRepository extends JpaRepository<ItemDoPedido, Integer> {

    @Query("""
            select new com.novosiga.novosiga.pedido.dto.ItemPedidoResumoDTO(
                p.idPedido,
                prod.descricaoProduto,
                i.quantidade,
                i.preco,
                i.subtotal
            )
            from ItemDoPedido i
            join i.pedido p
            join i.produto prod
            order by p.idPedido, i.idItem
            """)
    List<ItemPedidoResumoDTO> listarResumo();
}
