package com.eventos.service.impl;

import com.eventos.domain.Evento;
import com.eventos.repository.EventoRepository;
import com.eventos.service.EventoService;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class EventoServiceImpl implements EventoService {

    private final EventoRepository eventoRepository;

    public EventoServiceImpl(EventoRepository eventoRepository) {
        this.eventoRepository = eventoRepository;
    }

    @Override
    public List<Evento> listar() {
        return eventoRepository.findAll();
    }

    @Override
    public Evento guardar(Evento evento) {
        return eventoRepository.save(evento);
    }

    @Override
    public Evento obtenerPorId(Long id) {
        return eventoRepository.findById(id).orElse(null);
    }

    @Override
    public void eliminar(Long id) {
        eventoRepository.deleteById(id);
    }

    @Override
    public List<Evento> activos() {
        return eventoRepository.findByActivoTrue();
    }

    @Override
    public List<Evento> porFechas(LocalDate inicio, LocalDate fin) {
        return eventoRepository.findByFechaBetween(inicio, fin);
    }

    @Override
    public List<Evento> buscarNombre(String nombre) {
        return eventoRepository.findByNombreContaining(nombre);
    }

    @Override
    public long contarActivos() {
        return eventoRepository.countByActivoTrue();
    }
}