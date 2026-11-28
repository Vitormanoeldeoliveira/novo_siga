package com.novosiga.novosiga.curso.repository;

import com.novosiga.novosiga.curso.entity.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso, Integer> {
}
