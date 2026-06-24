package com.SpotifyBOOT.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.SpotifyBOOT.demo.model.Playlist;
import com.SpotifyBOOT.demo.service.PlaylistService;


@Controller
@RequestMapping("/playlists")
public class PlaylistController {

    @Autowired
    private PlaylistService servicio;

    @GetMapping
    public String listarPlaylists(Model modelo) {
        modelo.addAttribute("playlists", servicio.listarTodas());
        return "index"; // Retorna playlists.html
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioRegistro(Model modelo) {
        modelo.addAttribute("playlist", new Playlist());
        return "formulario"; // Retorna formulario.html
    }

    @PostMapping("/guardar")
    public String guardarPlaylist(@ModelAttribute("playlist") Playlist playlist) {
        servicio.guardar(playlist);
        return "redirect:/playlists";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable int id, Model modelo) {
        modelo.addAttribute("playlist", servicio.obtenerPorId(id));
        return "formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarPlaylist(@PathVariable int id) {
        servicio.eliminar(id);
        return "redirect:/playlists";
    }
}