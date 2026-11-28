package com.novosiga.novosiga.disciplina.service;

import com.novosiga.novosiga.disciplina.entity.Disciplina;
import com.novosiga.novosiga.disciplina.repository.DisciplinaRepository;
import com.novosiga.novosiga.disciplina.repository.DisciplinaSpec;
import com.novosiga.novosiga.support.Ordenacao;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class DisciplinaService {

    public static final Set<String> CAMPOS_TEXTO = Set.of("nomeDisciplina", "siglaDisciplina", "professor.nomeProfessor");
    public static final Set<String> CAMPOS = Set.of(
            "nomeDisciplina", "siglaDisciplina", "cargaHoraria", "professor.nomeProfessor");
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

    public List<Disciplina> buscar(String q, Integer professorId, Integer cursoId, String sort, String dir) {
        String campo = Ordenacao.campo(sort, "nomeDisciplina", CAMPOS);
        String sentido = Ordenacao.direcao(dir, "asc");
        return disciplinaRepository.findAll(
                DisciplinaSpec.daListagem(Ordenacao.textoBusca(q), professorId, cursoId),
                Ordenacao.sort(campo, sentido, CAMPOS_TEXTO));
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
