package com.novosiga.novosiga.aluno.service;

import java.util.List;

import com.novosiga.novosiga.dto.AlunoCursoDTO;
import org.springframework.stereotype.Service;

import com.novosiga.novosiga.aluno.entity.Aluno;
import com.novosiga.novosiga.aluno.repository.AlunoRepository;

@Service
public class AlunoService {

    //Injeção de dependência do repositório de alunos
    private final AlunoRepository alunoRepository;

    AlunoService(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;
    }

    //Método para salvar um aluno
    public Aluno save(Aluno aluno){
        return alunoRepository.save(aluno);
    }

    //Método para listar todos os alunos
    public List<Aluno> findAll(){
        return alunoRepository.findAll();
    }

    //Método para excluir um aluno pelo ID
    public void deleteById(Integer id){
        alunoRepository.deleteById(id);
    }

    //Método para buscar o aluno pelo ID
    public Aluno findById(Integer id){
        return alunoRepository.findById(id).orElse(null);
    }

    public boolean existeCpf(String cpf, Integer idAtual) {
        return alunoRepository.findByCpfAluno(cpf)
                .map(a -> !a.getIdAluno().equals(idAtual))
                .orElse(false);
    }

    public List<AlunoCursoDTO> listarAlunosPorCurso(){
        return alunoRepository.listarAlunosPorCurso();
    }
}
