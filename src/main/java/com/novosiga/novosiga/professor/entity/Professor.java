package com.novosiga.novosiga.professor.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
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
public class Professor {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer idProfessor;

    @NotBlank(message = "O nome é obrigatório")
    @Size(min = 3, max = 50, message = "O nome deve ter entre 3 e 50 caracteres")
    @Column(nullable = false, length = 50)
    private String nomeProfessor;

    @NotBlank(message = "O CPF é obrigatório")
    @Pattern(regexp = "(^\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}$)|(^\\d{11}$)", message = "CPF inválido (use 000.000.000-00)")
    @Column(nullable = false, length = 14)
    private String cpfProfessor;

    @NotBlank(message = "O RG é obrigatório")
    @Pattern(regexp = "(^\\d{2}\\.\\d{3}\\.\\d{3}-[\\dxX]$)|(^\\d{8,9}$)", message = "RG inválido (use 00.000.000-0)")
    @Column(nullable = false, length = 14)
    private String rgProfessor;

    @NotBlank(message = "O telefone é obrigatório")
    @Pattern(regexp = "^\\(?\\d{2}\\)?\\s?\\d{4,5}-?\\d{4}$", message = "Telefone inválido (use (00) 00000-0000)")
    @Column(nullable = false, length = 16)
    private String telefoneProfessor;

    @NotBlank(message = "O endereço é obrigatório")
    @Size(min = 5, max = 50, message = "O endereço deve ter entre 5 e 50 caracteres")
    @Column(nullable = false, length = 50)
    private String enderecoProfessor;

    @NotBlank(message = "A graduação é obrigatória")
    @Size(min = 3, max = 30, message = "A graduação deve ter entre 3 e 30 caracteres")
    @Column(nullable = false, length = 30)
    private String graduacaoProfessor;

    @Lob
    private byte[] fotoProfessor;

    @Column(length = 20)
    private String tipoFoto;
}
