package com.novosiga.novosiga.disciplina.controller;

import com.novosiga.novosiga.curso.entity.Curso;
import com.novosiga.novosiga.disciplina.entity.Disciplina;
import com.novosiga.novosiga.professor.entity.Professor;
import com.novosiga.novosiga.curso.service.CursoService;
import com.novosiga.novosiga.disciplina.service.DisciplinaService;
import com.novosiga.novosiga.professor.service.ProfessorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/disciplinas")
public class DisciplinaController {
    // Injeção de dependência
    @Autowired
    private DisciplinaService disciplinaService;

    @Autowired
    private ProfessorService professorService;

    @Autowired
    private CursoService cursoService;

    // Método para salvar uma disciplina
    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute("disciplina") Disciplina disciplina,
                         BindingResult result,
                         Model model) {

        if (result.hasErrors()) {
            List<Professor> professores = professorService.findAll();
            model.addAttribute("professores", professores);
            List<Curso> cursos = cursoService.findAll();
            model.addAttribute("cursos", cursos);
            return "disciplina/formularioDisciplina";
        }

        disciplinaService.save(disciplina);
        return "redirect:/disciplinas/listar";
    }

    // Método para listar uma disciplina
    @GetMapping("/listar")
    public String listar(Model model) {
        List<Disciplina> disciplinas = disciplinaService.findAll();
        model.addAttribute("disciplinas", disciplinas);
        return "disciplina/listarDisciplinas";
    }

    // Método para abrir o formulário para cadastro de disciplina
    @GetMapping("/criar")
    public String criarForm(Model model) {
        model.addAttribute("disciplina", new Disciplina());
        List<Professor> professores = professorService.findAll();
        model.addAttribute("professores", professores);
        List<Curso> cursos = cursoService.findAll();
        model.addAttribute("cursos",cursos);
        return "disciplina/formularioDisciplina";
    }

    // Método para excluir uma disciplina pelo ID
    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Integer id) {
        disciplinaService.deleteById(id);
        return "redirect:/disciplinas/listar";
    }

    // Método para editar uma disciplina pelo ID
    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable Integer id, Model model) {
        Disciplina disciplina = disciplinaService.findById(id);
        model.addAttribute("disciplina", disciplina);
        List<Professor> professores = professorService.findAll();
        model.addAttribute("professores", professores);
        List<Curso> cursos = cursoService.findAll();
        model.addAttribute("cursos",cursos);
        return "disciplina/formularioDisciplina";
    }
}
