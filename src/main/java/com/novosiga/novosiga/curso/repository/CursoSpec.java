package com.novosiga.novosiga.curso.repository;

import org.springframework.data.jpa.domain.Specification;

import com.novosiga.novosiga.curso.entity.Curso;
import com.novosiga.novosiga.support.Ordenacao;

public final class CursoSpec {

    private CursoSpec() {
    }

    public static Specification<Curso> daListagem(String termo) {
        return (root, query, cb) -> {
            if (termo.isEmpty()) {
                return cb.conjunction();
            }
            return cb.or(
                    Ordenacao.contem(cb, root.get("nomeCurso"), termo),
                    Ordenacao.contem(cb, root.get("descricaoCurso"), termo)
            );
        };
    }
}
