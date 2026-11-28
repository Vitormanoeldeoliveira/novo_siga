package com.novosiga.novosiga.disciplina.controller;

import com.novosiga.novosiga.curso.entity.Curso;
import com.novosiga.novosiga.disciplina.entity.Disciplina;
import com.novosiga.novosiga.professor.entity.Professor;
import com.novosiga.novosiga.curso.service.CursoService;
import com.novosiga.novosiga.disciplina.service.DisciplinaService;
import com.novosiga.novosiga.support.Ordenacao;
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
    public String listar(@RequestParam(required = false) String q,
                         @RequestParam(required = false) String professorId,
                         @RequestParam(required = false) String cursoId,
                         @RequestParam(required = false) String sort,
                         @RequestParam(required = false) String dir,
                         Model model) {
        Integer idProfessor = Ordenacao.inteiro(professorId);
        Integer idCurso = Ordenacao.inteiro(cursoId);
        String campo = Ordenacao.campo(sort, "nomeDisciplina", DisciplinaService.CAMPOS);
        String sentido = Ordenacao.direcao(dir, "asc");
        model.addAttribute("disciplinas", disciplinaService.buscar(q, idProfessor, idCurso, campo, sentido));
        model.addAttribute("professores", professorService.listarParaFiltro());
        model.addAttribute("cursos", cursoService.listarParaFiltro());
        model.addAttribute("q", Ordenacao.texto(q));
        model.addAttribute("professorId", idProfessor);
        model.addAttribute("cursoId", idCurso);
        model.addAttribute("sort", campo);
        model.addAttribute("dir", sentido);
        model.addAttribute("filtrado", !Ordenacao.texto(q).isEmpty() || idProfessor != null || idCurso != null);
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
