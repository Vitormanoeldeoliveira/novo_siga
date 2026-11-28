package com.novosiga.novosiga.relatorio.controller;

import com.novosiga.novosiga.aluno.entity.Aluno;
import com.novosiga.novosiga.aluno.service.AlunoService;
import com.novosiga.novosiga.support.Ordenacao;
import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.springframework.core.io.ClassPathResource;
import java.nio.charset.StandardCharsets;

import java.io.OutputStream;
import java.util.List;

@Controller
@RequestMapping("/relatorios")
public class RelatorioController {

    @Autowired
    private AlunoService alunoService;

    @Autowired
    private SpringTemplateEngine templateEngine;

    //Tela HTML
    @GetMapping("/alunos")
    public String relatorioAlunos(@RequestParam(required = false) String q,
                                  @RequestParam(required = false) String sort,
                                  @RequestParam(required = false) String dir,
                                  Model model){
        String campo = Ordenacao.campo(sort, "nomeAluno", AlunoService.CAMPOS_RELATORIO);
        String sentido = Ordenacao.direcao(dir, "asc");
        List<Aluno> alunos = alunoService.buscarRelatorio(q, campo, sentido);
        model.addAttribute("alunos", alunos);
        model.addAttribute("q", Ordenacao.texto(q));
        model.addAttribute("sort", campo);
        model.addAttribute("dir", sentido);
        model.addAttribute("filtrado", !Ordenacao.texto(q).isEmpty());
        return "relatorio/relatorioAlunos";
    }

    //Gerar PDF
    @GetMapping("/alunos/pdf")
    public void gerarPdf(@RequestParam(required = false) String q,
                         @RequestParam(required = false) String sort,
                         @RequestParam(required = false) String dir,
                         HttpServletResponse response) throws Exception {
        String campo = Ordenacao.campo(sort, "nomeAluno", AlunoService.CAMPOS_RELATORIO);
        String sentido = Ordenacao.direcao(dir, "asc");
        List<Aluno> alunos = alunoService.buscarRelatorio(q, campo, sentido);

        ClassPathResource cssResource = new ClassPathResource(
                "static/relatorio/relatorioAlunosPdf.css"
        );

        String pdfCss;
        try (var input = cssResource.getInputStream()) {
            pdfCss = new String(
                    input.readAllBytes(),
                    StandardCharsets.UTF_8
            );
        }

        Context context = new Context();
        context.setVariable("alunos", alunos);
        context.setVariable("pdfCss", pdfCss);

        String html = templateEngine.process(
                "relatorio/relatorioAlunosPdf",
                context
        );

        response.setContentType("application/pdf");
        response.setHeader(
                "Content-Disposition",
                "attachment; filename=relatorio-alunos.pdf"
        );

        try (OutputStream os = response.getOutputStream()) {
            PdfRendererBuilder builder = new PdfRendererBuilder();
            builder.withHtmlContent(html, null);
            builder.toStream(os);
            builder.run();
        }
    }
}
