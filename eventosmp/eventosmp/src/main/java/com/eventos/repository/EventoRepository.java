package com.eventos.repository;

import com.eventos.domain.Evento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface EventoRepository extends JpaRepository<Evento, Long> {

    List<Evento> findByActivoTrue();

    List<Evento> findByFechaBetween(LocalDate inicio, LocalDate fin);

    List<Evento> findByNombreContaining(String nombre);

    long countByActivoTrue();
}
