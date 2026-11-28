package com.novosiga.novosiga.curso.repository;

import com.novosiga.novosiga.curso.entity.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface CursoRepository extends JpaRepository<Curso, Integer>, JpaSpecificationExecutor<Curso> {
}
