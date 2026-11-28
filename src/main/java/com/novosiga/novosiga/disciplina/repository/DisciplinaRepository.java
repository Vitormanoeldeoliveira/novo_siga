package com.novosiga.novosiga.disciplina.repository;

import com.novosiga.novosiga.disciplina.entity.Disciplina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface DisciplinaRepository extends JpaRepository<Disciplina, Integer>, JpaSpecificationExecutor<Disciplina> {
}
