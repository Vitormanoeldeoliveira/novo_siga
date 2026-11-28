package com.novosiga.novosiga.pedido.controller;

import com.novosiga.novosiga.aluno.entity.Aluno;
import com.novosiga.novosiga.aluno.service.AlunoService;
import com.novosiga.novosiga.pedido.model.Pedido;
import com.novosiga.novosiga.pedido.service.PedidoService;
import com.novosiga.novosiga.support.Ordenacao;
import com.novosiga.novosiga.produto.model.Produto;
import com.novosiga.novosiga.produto.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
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
    public String listar(@RequestParam(required = false) String q,
                         @RequestParam(required = false) String de,
                         @RequestParam(required = false) String ate,
                         @RequestParam(required = false) String sort,
                         @RequestParam(required = false) String dir,
                         Model model) {
        LocalDate dataDe = Ordenacao.data(de);
        LocalDate dataAte = Ordenacao.data(ate);
        String campo = Ordenacao.campo(sort, "dataPedido", PedidoService.CAMPOS);
        String sentido = Ordenacao.direcao(dir, "desc");
        model.addAttribute("pedidos", pedidoService.buscar(q, dataDe, dataAte, campo, sentido));
        model.addAttribute("itensPorPedido", pedidoService.listarItensPorPedido());
        model.addAttribute("q", Ordenacao.texto(q));
        model.addAttribute("de", dataDe == null ? "" : dataDe.toString());
        model.addAttribute("ate", dataAte == null ? "" : dataAte.toString());
        model.addAttribute("sort", campo);
        model.addAttribute("dir", sentido);
        model.addAttribute("filtrado", !Ordenacao.texto(q).isEmpty() || dataDe != null || dataAte != null);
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
