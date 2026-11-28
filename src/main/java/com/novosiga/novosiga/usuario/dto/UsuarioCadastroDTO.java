package com.novosiga.novosiga.usuario.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsuarioCadastroDTO {

    @NotBlank(message = "O nome é obrigatório")
    @Size(min = 3, max = 50,
            message = "O nome deve ter entre 3 e 50 caracteres")
    private String nomeUsuario;

    @NotBlank(message = "O CPF é obrigatório")
    @Pattern(
            regexp = "(^\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}$)|(^\\d{11}$)",
            message = "CPF inválido (use 000.000.000-00)"
    )
    private String cpfUsuario;

    @NotBlank(message = "O login é obrigatório")
    @Size(min = 3, max = 30,
            message = "O login deve ter entre 3 e 30 caracteres")
    private String loginUsuario;

    // Aqui a senha ainda é o texto digitado no formulário.
    @NotBlank(message = "A senha é obrigatória")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&.])[A-Za-z\\d@$!%*?&.]{8,}$",
            message = "A senha deve ter no mínimo 8 caracteres, "
                    + "incluindo uma letra maiúscula, uma minúscula, "
                    + "um número e um símbolo permitido (@$!%*?&.)"
    )
    private String senhaUsuario;
}