package com.novosiga.novosiga.aluno.repository;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;

import org.springframework.data.jpa.domain.Specification;

import com.novosiga.novosiga.aluno.entity.Aluno;
import com.novosiga.novosiga.curso.entity.Curso;
import com.novosiga.novosiga.support.Ordenacao;

public final class AlunoSpec {

    private AlunoSpec() {
    }

    public static Specification<Aluno> daListagem(String termo, String estado, Integer cursoId) {
        return (root, query, cb) -> {
            List<Predicate> filtros = new ArrayList<>();
            Join<Aluno, Curso> curso = null;
            if (!termo.isEmpty() || cursoId != null) {
                curso = root.join("curso", JoinType.LEFT);
            }
            if (!termo.isEmpty()) {
                filtros.add(cb.or(
                        Ordenacao.contem(cb, root.get("nomeAluno"), termo),
                        Ordenacao.contem(cb, root.get("enderecoAluno"), termo),
                        Ordenacao.contem(cb, root.get("bairroAluno"), termo),
                        Ordenacao.contem(cb, root.get("cidadeAluno"), termo),
                        Ordenacao.contem(cb, root.get("cepAluno"), termo),
                        Ordenacao.contem(cb, root.get("telefoneAluno"), termo),
                        Ordenacao.contem(cb, root.get("cpfAluno"), termo),
                        Ordenacao.contem(cb, curso.get("nomeCurso"), termo)
                ));
            }
            if (!estado.isEmpty()) {
                filtros.add(cb.equal(cb.lower(root.get("estadoAluno")), estado.toLowerCase()));
            }
            if (cursoId != null) {
                filtros.add(cb.equal(curso.get("idCurso"), cursoId));
            }
            if (filtros.isEmpty()) {
                return cb.conjunction();
            }
            return cb.and(filtros.toArray(Predicate[]::new));
        };
    }

    public static Specification<Aluno> doRelatorio(String termo) {
        return (root, query, cb) -> {
            if (termo.isEmpty()) {
                return cb.conjunction();
            }
            return cb.or(
                    Ordenacao.contem(cb, root.get("nomeAluno"), termo),
                    Ordenacao.contem(cb, root.get("cpfAluno"), termo),
                    Ordenacao.contem(cb, root.get("telefoneAluno"), termo)
            );
        };
    }
}
