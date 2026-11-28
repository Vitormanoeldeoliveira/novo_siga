package com.novosiga.novosiga.produto.service;

import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.novosiga.novosiga.support.Ordenacao;

import com.novosiga.novosiga.produto.model.Produto;
import com.novosiga.novosiga.produto.repository.ProdutoRepository;

@Service
public class ProdutoService {

    public static final Set<String> CAMPOS_TEXTO = Set.of("descricaoProduto", "marcaProduto", "modeloProduto");
    public static final Set<String> CAMPOS = Set.of("descricaoProduto", "marcaProduto", "modeloProduto", "valorProduto");

    //injeção de dependencia do repositorio de produtos
    @Autowired
    private ProdutoRepository produtoRepository;

    //metodo para salvar um produto
    public Produto save(Produto produto){
        return produtoRepository.save(produto);
    }

    //metodo para listar todos os produtos
    public List<Produto> findAll(){
        return produtoRepository.findAll();
    }

    //metodo para buscar produtos com busca por texto, filtro por marca e ordenacao
    //transacao readOnly necessaria para ler o LOB (fotoProduto) no Postgres
    @Transactional(readOnly = true)
    public List<Produto> buscar(String q, String marca, String sort, String dir){
        String campo = Ordenacao.campo(sort, "descricaoProduto", CAMPOS);
        String sentido = Ordenacao.direcao(dir, "asc");
        return produtoRepository.buscar(
                Ordenacao.textoBusca(q),
                Ordenacao.texto(marca),
                Ordenacao.sort(campo, sentido, CAMPOS_TEXTO));
    }

    //metodo para listar as marcas distintas (dropdown de filtro)
    public List<String> findMarcas(){
        return produtoRepository.findMarcas();
    }

    //metodo para excluir um produto
    public void deleteById(Integer id){
        produtoRepository.deleteById(id);
    }

    //metodo para buscar o produto pelo ID
    public Produto findById(Integer id){
        return produtoRepository.findById(id).orElse(null);
    }
}
