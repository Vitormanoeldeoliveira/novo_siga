package com.novosiga.novosiga.curso.service;

import java.util.List;
import java.util.Set;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.novosiga.novosiga.curso.entity.Curso;
import com.novosiga.novosiga.curso.repository.CursoRepository;
import com.novosiga.novosiga.curso.repository.CursoSpec;
import com.novosiga.novosiga.support.Ordenacao;

@Service
public class CursoService {

    public static final Set<String> CAMPOS_TEXTO = Set.of("nomeCurso", "descricaoCurso");
    public static final Set<String> CAMPOS = Set.of("nomeCurso", "descricaoCurso", "cargaHoraria");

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

    public List<Curso> listarParaFiltro() {
        return cursoRepository.findAll(Sort.by(Sort.Order.asc("nomeCurso").ignoreCase()));
    }

    public List<Curso> buscar(String q, String sort, String dir) {
        String campo = Ordenacao.campo(sort, "nomeCurso", CAMPOS);
        String sentido = Ordenacao.direcao(dir, "asc");
        return cursoRepository.findAll(
                CursoSpec.daListagem(Ordenacao.textoBusca(q)),
                Ordenacao.sort(campo, sentido, CAMPOS_TEXTO));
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
