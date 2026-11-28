package com.novosiga.novosiga.curso.controller;

import com.novosiga.novosiga.curso.entity.Curso;
import com.novosiga.novosiga.curso.service.CursoService;
import com.novosiga.novosiga.support.Ordenacao;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cursos")
public class CursoController {

    // Injeção de dependência
    @Autowired
    private CursoService cursoService;

    // Método para salvar um curso
    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute("curso") Curso curso, BindingResult result) {
        if (result.hasErrors()) {
            return "curso/formularioCurso";
        }

        cursoService.save(curso);
        return "redirect:/cursos/listar";
    }

    // Método para listar um curso
    @GetMapping("/listar")
    public String listar(@RequestParam(required = false) String q,
                         @RequestParam(required = false) String sort,
                         @RequestParam(required = false) String dir,
                         Model model) {
        String campo = Ordenacao.campo(sort, "nomeCurso", CursoService.CAMPOS);
        String sentido = Ordenacao.direcao(dir, "asc");
        model.addAttribute("cursos", cursoService.buscar(q, campo, sentido));
        model.addAttribute("q", Ordenacao.texto(q));
        model.addAttribute("sort", campo);
        model.addAttribute("dir", sentido);
        model.addAttribute("filtrado", !Ordenacao.texto(q).isEmpty());
        return "curso/listarCursos";
    }

    // Método para abrir o formulário para cadastro de curso
    @GetMapping("/criar")
    public String criarForm(Model model) {
        model.addAttribute("curso", new Curso());
        return "curso/formularioCurso";
    }

    // Método para excluir um curso pelo ID
    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Integer id) {
        cursoService.deleteById(id);
        return "redirect:/cursos/listar";
    }

    // Método para editar um curso pelo ID
    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable Integer id, Model model) {
        Curso curso = cursoService.findById(id);
        model.addAttribute("curso", curso);
        return "curso/formularioCurso";
    }
}
