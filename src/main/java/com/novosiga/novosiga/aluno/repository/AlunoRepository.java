package com.novosiga.novosiga.aluno.repository;

import com.novosiga.novosiga.dto.AlunoCursoDTO;
import org.springframework.data.jpa.repository.JpaRepository;

import com.novosiga.novosiga.aluno.entity.Aluno;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface AlunoRepository extends JpaRepository<Aluno, Integer> {
    Optional<Aluno> findByCpfAluno(String cpfAluno);

    @Query("""
            SELECT new com.novosiga.novosiga.dto.AlunoCursoDTO(
                a.nomeAluno,
                c.nomeCurso
            )
            FROM Aluno a
            JOIN a.curso c
            ORDER BY c.nomeCurso, a.nomeAluno
            """)
    List<AlunoCursoDTO> listarAlunosPorCurso();
}
