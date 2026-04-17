package com.eventos.controllers;

import com.eventos.domain.Evento;
import com.eventos.service.EventoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/consultas")
public class ConsultaController {

    private final EventoService eventoService;

    public ConsultaController(EventoService eventoService) {
        this.eventoService = eventoService;
    }

    @GetMapping
    public String verConsultas() {
        return "consultas";
    }

    @PostMapping("/activos")
    public String eventosActivos(Model model) {
        List<Evento> resultados = eventoService.activos();
        model.addAttribute("titulo", "Eventos Activos");
        model.addAttribute("resultados", resultados);
        return "resultadoConsultas";
    }

    @PostMapping("/fechas")
    public String porFechas(@RequestParam("inicio") LocalDate inicio,
                            @RequestParam("fin") LocalDate fin,
                            Model model) {
        List<Evento> resultados = eventoService.porFechas(inicio, fin);
        model.addAttribute("titulo", "Eventos por rango de fechas");
        model.addAttribute("resultados", resultados);
        return "resultadoConsultas";
    }

    @PostMapping("/nombre")
    public String porNombre(@RequestParam("nombre") String nombre, Model model) {
        List<Evento> resultados = eventoService.buscarNombre(nombre);
        model.addAttribute("titulo", "Eventos por nombre");
        model.addAttribute("resultados", resultados);
        return "resultadoConsultas";
    }
}