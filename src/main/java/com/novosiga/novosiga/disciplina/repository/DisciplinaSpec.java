package com.novosiga.novosiga.disciplina.repository;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.persistence.criteria.Subquery;

import org.springframework.data.jpa.domain.Specification;

import com.novosiga.novosiga.disciplina.entity.Disciplina;
import com.novosiga.novosiga.support.Ordenacao;

public final class DisciplinaSpec {

    private DisciplinaSpec() {
    }

    public static Specification<Disciplina> daListagem(String termo, Integer professorId, Integer cursoId) {
        return (root, query, cb) -> {
            List<Predicate> filtros = new ArrayList<>();
            if (!termo.isEmpty()) {
                filtros.add(cb.or(
                        Ordenacao.contem(cb, root.get("nomeDisciplina"), termo),
                        Ordenacao.contem(cb, root.get("siglaDisciplina"), termo)
                ));
            }
            if (professorId != null) {
                filtros.add(cb.equal(root.get("professor").get("idProfessor"), professorId));
            }
            if (cursoId != null && query != null) {
                Subquery<Integer> disciplinasDoCurso = query.subquery(Integer.class);
                Root<Disciplina> origem = disciplinasDoCurso.from(Disciplina.class);
                disciplinasDoCurso.select(origem.get("idDisciplina"));
                disciplinasDoCurso.where(cb.equal(
                        origem.join("cursos", JoinType.INNER).get("idCurso"),
                        cursoId));
                filtros.add(root.get("idDisciplina").in(disciplinasDoCurso));
            }
            if (filtros.isEmpty()) {
                return cb.conjunction();
            }
            return cb.and(filtros.toArray(Predicate[]::new));
        };
    }
}
