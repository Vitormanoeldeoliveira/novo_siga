package com.novosiga.novosiga.pedido.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.novosiga.novosiga.pedido.dto.PedidoResumoDTO;
import com.novosiga.novosiga.pedido.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Integer> {

    @Query("""
            select new com.novosiga.novosiga.pedido.dto.PedidoResumoDTO(
                p.idPedido,
                p.dataPedido,
                a.nomeAluno,
                count(i.idItem),
                p.totalPedido
            )
            from Pedido p
            left join p.aluno a
            left join p.itens i
            group by p.idPedido, p.dataPedido, a.nomeAluno, p.totalPedido
            order by p.dataPedido desc, p.idPedido desc
            """)
    List<PedidoResumoDTO> listarResumo();
}
