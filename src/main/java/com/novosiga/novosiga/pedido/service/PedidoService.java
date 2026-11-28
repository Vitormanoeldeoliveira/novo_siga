package com.novosiga.novosiga.pedido.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.novosiga.novosiga.itemdopedido.model.ItemDoPedido;
import com.novosiga.novosiga.itemdopedido.repository.ItemPedidoRepository;
import com.novosiga.novosiga.pedido.dto.ItemPedidoResumoDTO;
import com.novosiga.novosiga.pedido.dto.PedidoResumoDTO;
import com.novosiga.novosiga.pedido.model.Pedido;
import com.novosiga.novosiga.produto.model.Produto;
import com.novosiga.novosiga.pedido.repository.PedidoRepository;
import com.novosiga.novosiga.produto.repository.ProdutoRepository;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private ItemPedidoRepository itemPedidoRepository;

    public List<PedidoResumoDTO> listarResumo() {
        return pedidoRepository.listarResumo();
    }

    public Map<Integer, List<ItemPedidoResumoDTO>> listarItensPorPedido() {
        Map<Integer, List<ItemPedidoResumoDTO>> porPedido = new LinkedHashMap<>();
        for (ItemPedidoResumoDTO item : itemPedidoRepository.listarResumo()) {
            porPedido.computeIfAbsent(item.getIdPedido(), id -> new ArrayList<>()).add(item);
        }
        return porPedido;
    }

    // Método para salvar um pedido
    public Pedido salvarPedido(Pedido pedido){
        pedido.setDataPedido(LocalDate.now());

        //Para cada item do pedido
        for(ItemDoPedido item : pedido.getItens()){
            //Buscar o produto no BD
            Produto produto = produtoRepository.findById(item.getProduto().getIdProduto()).orElseThrow(() -> new RuntimeException("Produto não encontrado"));

            //Define o produto completo no item
            item.setProduto(produto);

            //Define o preco atual do produto
            item.setPreco(produto.getValorProduto());

            //Calcula o subtotal
            item.atualizarSubtotal();

            //Liga o item ao pedido
            item.setPedido(pedido);
        }

        //Calcula total do pedido
        pedido.atualizarTotal();

        //Salva tudo
        return  pedidoRepository.save(pedido);
    }

}
