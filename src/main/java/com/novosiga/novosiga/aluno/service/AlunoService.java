package com.novosiga.novosiga.aluno.service;

import java.util.List;
import java.util.Set;

import com.novosiga.novosiga.aluno.repository.AlunoSpec;
import com.novosiga.novosiga.dto.AlunoCursoDTO;
import com.novosiga.novosiga.support.Ordenacao;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.novosiga.novosiga.aluno.entity.Aluno;
import com.novosiga.novosiga.aluno.repository.AlunoRepository;

@Service
public class AlunoService {

    public static final Set<String> CAMPOS = Set.of(
            "nomeAluno", "enderecoAluno", "bairroAluno", "cidadeAluno", "estadoAluno",
            "cepAluno", "telefoneAluno", "cpfAluno", "curso.nomeCurso");

    public static final Set<String> CAMPOS_RELATORIO = Set.of("nomeAluno", "cpfAluno", "telefoneAluno");

    public static final Set<String> CAMPOS_POR_CURSO = Set.of("nomeAluno", "curso.nomeCurso");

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

    @Transactional(readOnly = true)
    public List<Aluno> buscar(String q, String estado, Integer cursoId, String sort, String dir) {
        String campo = Ordenacao.campo(sort, "nomeAluno", CAMPOS);
        String sentido = Ordenacao.direcao(dir, "asc");
        return alunoRepository.findAll(
                AlunoSpec.daListagem(Ordenacao.textoBusca(q), Ordenacao.texto(estado), cursoId),
                Ordenacao.sort(campo, sentido, CAMPOS));
    }

    @Transactional(readOnly = true)
    public List<Aluno> buscarRelatorio(String q, String sort, String dir) {
        String campo = Ordenacao.campo(sort, "nomeAluno", CAMPOS_RELATORIO);
        String sentido = Ordenacao.direcao(dir, "asc");
        return alunoRepository.findAll(
                AlunoSpec.doRelatorio(Ordenacao.textoBusca(q)),
                Ordenacao.sort(campo, sentido, CAMPOS_RELATORIO));
    }

    public List<String> listarEstados() {
        return alunoRepository.findEstados();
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

    public List<AlunoCursoDTO> buscarPorCurso(String q, Integer cursoId, String sort, String dir) {
        String campo = Ordenacao.campo(sort, "nomeAluno", CAMPOS_POR_CURSO);
        String sentido = Ordenacao.direcao(dir, "asc");
        return alunoRepository.buscarPorCurso(
                Ordenacao.textoBusca(q),
                cursoId == null,
                cursoId == null ? 0 : cursoId,
                Ordenacao.sort(campo, sentido, CAMPOS_POR_CURSO));
    }
}
