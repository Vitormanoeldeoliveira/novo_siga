package com.novosiga.novosiga.curso.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Curso {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer idCurso;

    @NotBlank(message = "O nome do curso é obrigatório")
    @Size(min = 3, max = 50, message = "O nome deve ter entre 3 e 50 caracteres")
    @Column(nullable = false, length = 50)
    private String nomeCurso;

    @NotBlank(message = "A descrição do curso é obrigatória")
    @Size(min = 5, max = 100, message = "A descrição deve ter entre 5 e 100 caracteres")
    @Column(nullable = false, length = 100)
    private String descricaoCurso;

    @NotNull(message = "A carga horária é obrigatória")
    @Min(value = 1, message = "A carga horária deve ser de no mínimo 1 hora")
    @Column(nullable = false)
    private Integer cargaHoraria;
}
