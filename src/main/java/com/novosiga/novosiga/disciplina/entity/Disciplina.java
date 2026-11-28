package com.novosiga.novosiga.disciplina.entity;

import com.novosiga.novosiga.curso.entity.Curso;
import com.novosiga.novosiga.professor.entity.Professor;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Disciplina {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer idDisciplina;

    @NotBlank(message = "O nome da disciplina é obrigatório")
    @Size(min = 3, max = 50, message = "O nome deve ter entre 3 e 50 caracteres")
    @Column(nullable = false, length = 50)
    private String nomeDisciplina;

    @NotBlank(message = "A sigla é obrigatória")
    @Size(min = 2, max = 6, message = "A sigla deve ter entre 2 e 6 caracteres")
    @Column(nullable = false, length = 6)
    private String siglaDisciplina;

    @NotNull(message = "A carga horária é obrigatória")
    @Min(value = 1, message = "A carga horária mínima é de 1 hora")
    @Column(nullable = false)
    private Integer cargaHoraria;

    @NotNull(message = "Selecione um professor")
    @ManyToOne
    @JoinColumn(name = "nome_Professor_fk")
    private Professor professor;

    @ManyToMany
    @JoinTable(
            name = "disciplina_curso",
            joinColumns = @JoinColumn(name = "id_Disciplina_fk"),
            inverseJoinColumns = @JoinColumn(name = "nome_Curso_fk")
    )
    private List<Curso> cursos;
}
