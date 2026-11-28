package com.novosiga.novosiga.usuario.controller;

import com.novosiga.novosiga.usuario.dto.UsuarioCadastroDTO;
import com.novosiga.novosiga.usuario.entity.Usuario;
import com.novosiga.novosiga.usuario.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/criar")
    public String criarForm(Model model) {
        model.addAttribute("usuario", new UsuarioCadastroDTO());
        return "usuario/formularioUsuario";
    }

    @PostMapping("/salvar")
    public String salvar(
            @Valid @ModelAttribute("usuario") UsuarioCadastroDTO dto,
            BindingResult result) {

        if (result.hasErrors()) {
            return "usuario/formularioUsuario";
        }

        Usuario usuario = new Usuario();
        usuario.setNomeUsuario(dto.getNomeUsuario());
        usuario.setCpfUsuario(dto.getCpfUsuario());
        usuario.setLoginUsuario(dto.getLoginUsuario());
        usuario.setSenhaUsuario(dto.getSenhaUsuario());
        usuario.setRole("ROLE_USER");

        usuarioService.save(usuario);

        return "redirect:/login";
    }
}