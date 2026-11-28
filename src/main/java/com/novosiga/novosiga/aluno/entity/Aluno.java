package com.novosiga.novosiga.aluno.entity;

import com.novosiga.novosiga.curso.entity.Curso;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.persistence.ManyToOne;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Aluno {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer idAluno;

    @NotBlank(message = "O nome é obrigatório")
    @Size(min = 3, max = 50, message = "O nome deve ter entre 3 e 50 caracteres")
    @Column(nullable = false, length = 50)
    private String nomeAluno;

    @NotBlank(message = "O endereço é obrigatório")
    @Column(nullable = false, length = 40)
    private String enderecoAluno;

    @NotBlank(message = "O bairro é obrigatório")
    @Column(nullable = false, length = 40)
    private String bairroAluno;

    @NotBlank(message = "A cidade é obrigatória")
    @Column(nullable = false, length = 30)
    private String cidadeAluno;

    @NotBlank(message = "O estado é obrigatório")
    @Size(min = 2, max = 2, message = "Informe a sigla do estado com 2 letras (ex: SP)")
    @Column(nullable = false, length = 2)
    private String estadoAluno;

    @NotBlank(message = "O CEP é obrigatório")
    @Pattern(regexp = "^\\d{5}-?\\d{3}$", message = "CEP inválido (use 00000-000)")
    @Column(nullable = false, length = 10)
    private String cepAluno;

    @NotBlank(message = "O telefone é obrigatório")
    @Pattern(regexp = "^\\(?\\d{2}\\)?\\s?\\d{4,5}-?\\d{4}$", message = "Telefone inválido (use (00) 00000-0000)")
    @Column(nullable = false, length = 16)
    private String telefoneAluno;

    @NotBlank(message = "O CPF é obrigatório")
    @Pattern(regexp = "(^\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}$)|(^\\d{11}$)", message = "CPF inválido (use 000.000.000-00)")
    @Column(nullable = false, length = 14)
    private String cpfAluno;

    @Lob
    private byte[] fotoAluno;

    @Column(length = 20)
    private String tipoFoto;

    @ManyToOne
    @JoinColumn(name = "id_Curso_fk")
    private Curso curso;
}
