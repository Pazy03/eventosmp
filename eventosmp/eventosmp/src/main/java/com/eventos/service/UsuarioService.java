package com.eventos.service;

import com.eventos.domain.Usuario;
import java.util.List;

public interface UsuarioService {
    List<Usuario> listar();
    Usuario guardar(Usuario usuario);
    Usuario obtenerPorId(Long id);
    void eliminar(Long id);
}
