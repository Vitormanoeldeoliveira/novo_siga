package com.novosiga.novosiga.curso.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.novosiga.novosiga.curso.entity.Curso;
import com.novosiga.novosiga.curso.repository.CursoRepository;

@Service
public class CursoService {

    //Injeção de dependência do repositório de alunos
    private final CursoRepository cursoRepository;

    CursoService(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    //Método para salvar um curso
    public Curso save(Curso curso){
        return cursoRepository.save(curso);
    }

    //Método para listar todos os cursos
    public List<Curso> findAll(){
        return cursoRepository.findAll();
    }

    //Método para excluir um curso pelo ID
    public void deleteById(Integer id){
        cursoRepository.deleteById(id);
    }

    //Método para buscar o curso pelo ID
    public Curso findById(Integer id){
        return cursoRepository.findById(id).orElse(null);
    }
}
