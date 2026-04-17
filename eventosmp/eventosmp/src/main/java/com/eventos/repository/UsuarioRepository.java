package com.eventos.repository;

import com.eventos.domain.Rol;
import com.eventos.domain.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    List<Usuario> findByRol(Rol rol);

    Optional<Usuario> findByEmail(String email);
}