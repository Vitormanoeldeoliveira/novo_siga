package com.novosiga.novosiga.professor.repository;

import com.novosiga.novosiga.professor.entity.Professor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfessorRepository extends JpaRepository<Professor, Integer> {
}
