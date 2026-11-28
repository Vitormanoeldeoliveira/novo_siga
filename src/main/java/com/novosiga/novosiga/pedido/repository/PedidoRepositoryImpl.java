package com.novosiga.novosiga.pedido.repository;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import com.novosiga.novosiga.pedido.dto.PedidoResumoDTO;

public class PedidoRepositoryImpl implements PedidoRepositoryCustom {

    private final EntityManager entityManager;

    public PedidoRepositoryImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<PedidoResumoDTO> buscar(String q, LocalDate de, LocalDate ate, String sort, String dir) {
        String ordenacao = switch (sort) {
            case "nomeAluno" -> "lower(coalesce(a.nomeAluno, ''))";
            case "quantidadeItens" -> "count(i.idItem)";
            case "totalPedido" -> "p.totalPedido";
            default -> "p.dataPedido";
        };
        String sentido = "desc".equals(dir) ? "desc" : "asc";

        StringBuilder jpql = new StringBuilder("""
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
                where 1 = 1
                """);

        boolean temBusca = q != null && !q.isBlank();
        if (temBusca) {
            jpql.append("""
                     and (
                        lower(coalesce(a.nomeAluno, '')) like concat('%', :q, '%') escape '\\'
                        or exists (
                            select 1 from ItemDoPedido item
                            join item.produto produto
                            where item.pedido = p
                            and lower(produto.descricaoProduto) like concat('%', :q, '%') escape '\\'
                        )
                     )
                    """);
        }
        if (de != null) {
            jpql.append(" and p.dataPedido >= :de");
        }
        if (ate != null) {
            jpql.append(" and p.dataPedido <= :ate");
        }
        jpql.append(" group by p.idPedido, p.dataPedido, a.nomeAluno, p.totalPedido");
        jpql.append(" order by ").append(ordenacao).append(' ').append(sentido);
        jpql.append(", p.idPedido desc");

        TypedQuery<PedidoResumoDTO> query = entityManager.createQuery(jpql.toString(), PedidoResumoDTO.class);
        if (temBusca) {
            query.setParameter("q", q);
        }
        if (de != null) {
            query.setParameter("de", de);
        }
        if (ate != null) {
            query.setParameter("ate", ate);
        }
        return query.getResultList();
    }
}
