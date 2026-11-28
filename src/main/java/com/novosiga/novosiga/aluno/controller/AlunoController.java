package com.novosiga.novosiga.aluno.controller;

import java.util.List;

import com.novosiga.novosiga.curso.entity.Curso;
import com.novosiga.novosiga.curso.service.CursoService;
import com.novosiga.novosiga.dto.AlunoCursoDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;

import com.novosiga.novosiga.aluno.entity.Aluno;
import com.novosiga.novosiga.aluno.service.AlunoService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/alunos")
public class AlunoController {

    // Injeção de dependência
    @Autowired
    private AlunoService alunoService;

    @Autowired
    private CursoService cursoService;

    // Método para salvar um aluno
    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute("aluno") Aluno aluno,
                         BindingResult result,
                         @RequestParam("foto") MultipartFile foto,
                         Model model) {

        // Se houver erros de validação (campos vazios, CPF/telefone incorretos)
        if (result.hasErrors()) {
            List<Curso> cursos = cursoService.findAll();
            model.addAttribute("cursos", cursos);
            return "aluno/formularioAluno"; // Retorna para a página mantendo os erros
        }

        try {
            if (!foto.isEmpty()) {
                aluno.setFotoAluno(foto.getBytes());
                aluno.setTipoFoto(foto.getContentType());
            } else if (aluno.getIdAluno() != null) {
                Aluno alunoExistente = alunoService.findById(aluno.getIdAluno());
                if (alunoExistente != null) {
                    aluno.setFotoAluno(alunoExistente.getFotoAluno());
                    aluno.setTipoFoto(alunoExistente.getTipoFoto());
                }
            }
            alunoService.save(aluno);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/alunos/listar";
    }

    // Método para listar um aluno
    @GetMapping("/listar")
    public String listar(Model model) {
        List<Aluno> alunos = alunoService.findAll();
        model.addAttribute("alunos", alunos);
        return "aluno/listarAlunos";
    }

    // Método para abrir o formulário para cadastro de aluno
    @GetMapping("/criar")
    public String criarForm(Model model) {
        model.addAttribute("aluno", new Aluno());
        List<Curso> cursos = cursoService.findAll();
        model.addAttribute("cursos",cursos);
        return "aluno/formularioAluno";
    }

    // Método para excluir um aluno pelo ID
    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Integer id) {
        alunoService.deleteById(id);
        return "redirect:/alunos/listar";
    }

    // Método para editar um aluno pelo ID
    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable Integer id, Model model) {
        Aluno aluno = alunoService.findById(id);
        model.addAttribute("aluno", aluno);
        List<Curso> cursos = cursoService.findAll();
        model.addAttribute("cursos",cursos);
        return "aluno/formularioAluno";
    }

    // Método para listar a foto
    @GetMapping("/foto/{id}")
    public ResponseEntity<byte[]> foto(@PathVariable Integer id) {
        Aluno aluno = alunoService.findById(id);
        if (aluno == null || aluno.getFotoAluno() == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(aluno.getTipoFoto()))
                .body(aluno.getFotoAluno());
    }

    @GetMapping("/alunos-por-curso")
    public String listarAlunosPorCurso(Model model){
        List<AlunoCursoDTO> alunos = alunoService.listarAlunosPorCurso();
        model.addAttribute("alunos", alunos);
        return "aluno/alunosPorCurso";
    }
}
