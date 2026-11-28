package com.novosiga.novosiga.aluno.repository;

import com.novosiga.novosiga.dto.AlunoCursoDTO;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.novosiga.novosiga.aluno.entity.Aluno;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface AlunoRepository extends JpaRepository<Aluno, Integer>, JpaSpecificationExecutor<Aluno> {
    Optional<Aluno> findByCpfAluno(String cpfAluno);

    @Query("""
            SELECT new com.novosiga.novosiga.dto.AlunoCursoDTO(
                a.nomeAluno,
                c.nomeCurso
            )
            FROM Aluno a
            JOIN a.curso c
            WHERE (:q = '' OR LOWER(a.nomeAluno) LIKE CONCAT('%', :q, '%') ESCAPE '\\'
                OR LOWER(c.nomeCurso) LIKE CONCAT('%', :q, '%') ESCAPE '\\')
            AND (:semCurso = true OR c.idCurso = :cursoId)
            """)
    List<AlunoCursoDTO> buscarPorCurso(@Param("q") String q,
                                       @Param("semCurso") boolean semCurso,
                                       @Param("cursoId") Integer cursoId,
                                       Sort sort);

    @Query("""
            SELECT DISTINCT a.estadoAluno FROM Aluno a
            WHERE a.estadoAluno IS NOT NULL AND a.estadoAluno <> ''
            ORDER BY a.estadoAluno
            """)
    List<String> findEstados();
}
