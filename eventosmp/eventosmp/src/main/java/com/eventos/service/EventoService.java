package com.eventos.service;

import com.eventos.domain.Evento;
import java.time.LocalDate;
import java.util.List;

public interface EventoService {
    List<Evento> listar();
    Evento guardar(Evento evento);
    Evento obtenerPorId(Long id);
    void eliminar(Long id);

    List<Evento> activos();
    List<Evento> porFechas(LocalDate inicio, LocalDate fin);
    List<Evento> buscarNombre(String nombre);
    long contarActivos();
}