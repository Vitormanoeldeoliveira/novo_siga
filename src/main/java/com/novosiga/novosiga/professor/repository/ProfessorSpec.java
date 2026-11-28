package com.novosiga.novosiga.professor.repository;

import org.springframework.data.jpa.domain.Specification;

import com.novosiga.novosiga.professor.entity.Professor;
import com.novosiga.novosiga.support.Ordenacao;

public final class ProfessorSpec {

    private ProfessorSpec() {
    }

    public static Specification<Professor> daListagem(String termo) {
        return (root, query, cb) -> {
            if (termo.isEmpty()) {
                return cb.conjunction();
            }
            return cb.or(
                    Ordenacao.contem(cb, root.get("nomeProfessor"), termo),
                    Ordenacao.contem(cb, root.get("cpfProfessor"), termo),
                    Ordenacao.contem(cb, root.get("rgProfessor"), termo),
                    Ordenacao.contem(cb, root.get("telefoneProfessor"), termo),
                    Ordenacao.contem(cb, root.get("enderecoProfessor"), termo),
                    Ordenacao.contem(cb, root.get("graduacaoProfessor"), termo)
            );
        };
    }
}
