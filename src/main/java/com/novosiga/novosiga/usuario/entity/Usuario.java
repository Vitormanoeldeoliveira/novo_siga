package com.novosiga.novosiga.usuario.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer idUsuario;

    @NotBlank(message = "O nome é obrigatório")
    @Size(min = 3, max = 50, message = "O nome deve ter entre 3 e 50 caracteres")
    @Column(nullable = false, length = 50)
    private String nomeUsuario;

    @NotBlank(message = "O CPF é obrigatório")
    @Pattern(regexp = "(^\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}$)|(^\\d{11}$)", message = "CPF inválido (use 000.000.000-00)")
    @Column(nullable = false, length = 14)
    private String cpfUsuario;

    @NotBlank(message = "O login é obrigatório")
    @Size(min = 3, max = 30, message = "O login deve ter entre 3 e 30 caracteres")
    @Column(nullable = false, length = 30)
    private String loginUsuario;

    @NotBlank(message = "A senha é obrigatória")
    @Column(nullable = false, length = 150)
    private String senhaUsuario;

    private String role = "ROLE_USER";
}