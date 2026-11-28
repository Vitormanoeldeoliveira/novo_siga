package com.novosiga.novosiga.professor.controller;

import com.novosiga.novosiga.professor.entity.Professor;
import com.novosiga.novosiga.professor.service.ProfessorService;
import com.novosiga.novosiga.support.Ordenacao;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Controller
@RequestMapping("/professores")
public class ProfessorController {
    // Injeção de dependência
    @Autowired
    private ProfessorService professorService;

    // Método para salvar um professor
    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute("professor") Professor professor,
                         BindingResult result,
                         @RequestParam("foto") MultipartFile foto,
                         Model model) {

        if (result.hasErrors()) {
            return "professor/formularioProfessor";
        }

        try {
            if (!foto.isEmpty()) {
                professor.setFotoProfessor(foto.getBytes());
                professor.setTipoFoto(foto.getContentType());
            } else if (professor.getIdProfessor() != null) {
                Professor professorExistente = professorService.findById(professor.getIdProfessor());
                if (professorExistente != null) {
                    professor.setFotoProfessor(professorExistente.getFotoProfessor());
                    professor.setTipoFoto(professorExistente.getTipoFoto());
                }
            }
            professorService.save(professor);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/professores/listar";
    }

    // Método para listar um professor
    @GetMapping("/listar")
    public String listar(@RequestParam(required = false) String q,
                         @RequestParam(required = false) String sort,
                         @RequestParam(required = false) String dir,
                         Model model) {
        String campo = Ordenacao.campo(sort, "nomeProfessor", ProfessorService.CAMPOS);
        String sentido = Ordenacao.direcao(dir, "asc");
        model.addAttribute("professores", professorService.buscar(q, campo, sentido));
        model.addAttribute("q", Ordenacao.texto(q));
        model.addAttribute("sort", campo);
        model.addAttribute("dir", sentido);
        model.addAttribute("filtrado", !Ordenacao.texto(q).isEmpty());
        return "professor/listarProfessores";
    }

    // Método para abrir o formulário para cadastro de professor
    @GetMapping("/criar")
    public String criarForm(Model model) {
        model.addAttribute("professor", new Professor());
        return "professor/formularioProfessor";
    }

    // Método para excluir um professor pelo ID
    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Integer id) {
        professorService.deleteById(id);
        return "redirect:/professores/listar";
    }

    // Método para editar um professor pelo ID
    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable Integer id, Model model) {
        Professor professor = professorService.findById(id);
        model.addAttribute("professor", professor);
        return "professor/formularioProfessor";
    }

    // Método para listar a foto
    @GetMapping("/foto/{id}")
    public ResponseEntity<byte[]> foto(@PathVariable Integer id) {
        Professor professor = professorService.findById(id);
        if (professor == null || professor.getFotoProfessor() == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(professor.getTipoFoto()))
                .body(professor.getFotoProfessor());
    }
}
