package com.novosiga.novosiga.professor.service;

import com.novosiga.novosiga.professor.entity.Professor;
import com.novosiga.novosiga.professor.repository.ProfessorRepository;
import com.novosiga.novosiga.professor.repository.ProfessorSpec;
import com.novosiga.novosiga.support.Ordenacao;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

@Service
public class ProfessorService {

    public static final Set<String> CAMPOS = Set.of(
            "nomeProfessor", "cpfProfessor", "rgProfessor", "telefoneProfessor",
            "enderecoProfessor", "graduacaoProfessor");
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

    public List<Professor> listarParaFiltro() {
        return professorRepository.findAll(Sort.by(Sort.Order.asc("nomeProfessor").ignoreCase()));
    }

    @Transactional(readOnly = true)
    public List<Professor> buscar(String q, String sort, String dir) {
        String campo = Ordenacao.campo(sort, "nomeProfessor", CAMPOS);
        String sentido = Ordenacao.direcao(dir, "asc");
        return professorRepository.findAll(
                ProfessorSpec.daListagem(Ordenacao.textoBusca(q)),
                Ordenacao.sort(campo, sentido, CAMPOS));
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
