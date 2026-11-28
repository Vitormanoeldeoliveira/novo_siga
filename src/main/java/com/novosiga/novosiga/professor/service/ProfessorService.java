package com.novosiga.novosiga.professor.service;

import com.novosiga.novosiga.professor.entity.Professor;
import com.novosiga.novosiga.professor.repository.ProfessorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfessorService {
    //Injeção de dependência do repositório de professores
    private final ProfessorRepository professorRepository;

    ProfessorService(ProfessorRepository professorRepository) {
        this.professorRepository = professorRepository;
    }

    //Método para salvar um professor
    public Professor save(Professor professor){
        return professorRepository.save(professor);
    }

    //Método para listar todos os professores
    public List<Professor> findAll(){
        return professorRepository.findAll();
    }

    //Método para excluir um professor pelo ID
    public void deleteById(Integer id){
        professorRepository.deleteById(id);
    }

    //Método para buscar o professor pelo ID
    public Professor findById(Integer id){
        return professorRepository.findById(id).orElse(null);
    }
}
