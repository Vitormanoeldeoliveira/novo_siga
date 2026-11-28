package com.novosiga.novosiga.disciplina.service;

import com.novosiga.novosiga.disciplina.entity.Disciplina;
import com.novosiga.novosiga.disciplina.repository.DisciplinaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DisciplinaService {
    //Injeção de dependência do repositório de disciplinas
    private final DisciplinaRepository disciplinaRepository;

    DisciplinaService(DisciplinaRepository disciplinaRepository) {
        this.disciplinaRepository = disciplinaRepository;
    }

    //Método para salvar uma disciplina
    public Disciplina save(Disciplina disciplina){
        return disciplinaRepository.save(disciplina);
    }

    //Método para listar todas as disciplinas
    public List<Disciplina> findAll(){
        return disciplinaRepository.findAll();
    }

    //Método para excluir uma disciplina pelo ID
    public void deleteById(Integer id){
        disciplinaRepository.deleteById(id);
    }

    //Método para buscar a disciplina pelo ID
    public Disciplina findById(Integer id){
        return disciplinaRepository.findById(id).orElse(null);
    }
}
