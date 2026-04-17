package com.eventos.service;

import com.eventos.domain.Rol;
import java.util.List;

public interface RolService {
    List<Rol> listar();
    Rol guardar(Rol rol);
    Rol obtenerPorId(Long id);
    void eliminar(Long id);
}
