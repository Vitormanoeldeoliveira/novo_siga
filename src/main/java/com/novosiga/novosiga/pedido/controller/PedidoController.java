package com.novosiga.novosiga.pedido.controller;

import com.novosiga.novosiga.aluno.entity.Aluno;
import com.novosiga.novosiga.aluno.service.AlunoService;
import com.novosiga.novosiga.pedido.model.Pedido;
import com.novosiga.novosiga.pedido.service.PedidoService;
import com.novosiga.novosiga.produto.model.Produto;
import com.novosiga.novosiga.produto.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @Autowired
    private AlunoService alunoService;

    @Autowired
    private ProdutoService produtoService;

    //Endpoint responsável por salvar(JSON usado pelo fetch)
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void salvarPedido(@RequestBody Pedido pedido) {
        pedidoService.salvarPedido(pedido);
    }

    @GetMapping("/listar")
    public String listar(Model model) {
        model.addAttribute("pedidos", pedidoService.listarResumo());
        model.addAttribute("itensPorPedido", pedidoService.listarItensPorPedido());
        return "pedido/listarPedidos";
    }

    //Abrir a tela de cadastro
    @GetMapping("/criar")
    public String criarForm(Model model){
        model.addAttribute("pedido", new Pedido());

        List<Aluno> alunos = alunoService.findAll();
        model.addAttribute("alunos", alunos);

        List<Produto> produtos = produtoService.findAll();
        model.addAttribute("produtos", produtos);

        return "pedido/formularioPedido";
    }
}
