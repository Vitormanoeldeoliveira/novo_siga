package com.novosiga.novosiga.relatorio.controller;

import com.novosiga.novosiga.aluno.entity.Aluno;
import com.novosiga.novosiga.aluno.service.AlunoService;
import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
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
    public String relatorioAlunos(Model model){
        List<Aluno> alunos = alunoService.findAll();
        model.addAttribute("alunos", alunos);
        return "relatorio/relatorioAlunos";
    }

    //Gerar PDF
    @GetMapping("/alunos/pdf")
    public void gerarPdf(HttpServletResponse response) throws Exception {
        List<Aluno> alunos = alunoService.findAll();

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
