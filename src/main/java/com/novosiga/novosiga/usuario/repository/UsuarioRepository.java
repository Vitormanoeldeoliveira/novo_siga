package com.novosiga.novosiga.usuario.repository;

import com.novosiga.novosiga.usuario.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository <Usuario, Integer> {

    Optional<Usuario> findByLoginUsuario(String loginUsuario);

}
