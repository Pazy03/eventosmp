package com.eventos.controllers;

import com.eventos.domain.Usuario;
import com.eventos.service.CorreoService;
import com.eventos.service.RolService;
import com.eventos.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final RolService rolService;
    private final CorreoService correoService;

    public UsuarioController(UsuarioService usuarioService, RolService rolService, CorreoService correoService) {
        this.usuarioService = usuarioService;
        this.rolService = rolService;
        this.correoService = correoService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("usuarios", usuarioService.listar());
        return "usuarios/list";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        Usuario usuario = new Usuario();
        usuario.setActivo(true);
        model.addAttribute("usuario", usuario);
        model.addAttribute("roles", rolService.listar());
        return "usuarios/form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Usuario usuario) {
        boolean esNuevo = usuario.getId() == null;
        usuarioService.guardar(usuario);
        if (esNuevo && usuario.getEmail() != null && !usuario.getEmail().isBlank()) {
            correoService.enviarCorreoBienvenida(usuario.getEmail(), usuario.getNombre());
        }
        return "redirect:/usuarios";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("usuario", usuarioService.obtenerPorId(id));
        model.addAttribute("roles", rolService.listar());
        return "usuarios/form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        usuarioService.eliminar(id);
        return "redirect:/usuarios";
    }

    @GetMapping("/detalle/{id}")
    public String detalle(@PathVariable Long id, Model model) {
        model.addAttribute("usuario", usuarioService.obtenerPorId(id));
        return "usuarios/detail";
    }
}
