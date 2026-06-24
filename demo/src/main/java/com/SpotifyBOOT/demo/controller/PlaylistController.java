package com.SpotifyBOOT.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.SpotifyBOOT.demo.model.Playlist;
import com.SpotifyBOOT.demo.service.PlaylistService;
import com.SpotifyBOOT.demo.service.GeneroService;


@Controller
@RequestMapping("/playlists")
public class PlaylistController {

     @Autowired
    private PlaylistService playlistServicio;

    @Autowired
    private GeneroService generoServicio;

    @GetMapping
    public String listarPlaylists(Model modelo) {
        modelo.addAttribute("playlists", playlistServicio.listarTodas());
        return "index"; 
    }

   @GetMapping("/nuevo")
    public String mostrarFormularioRegistro(Model modelo) {
        modelo.addAttribute("playlist", new Playlist());
        // Pasamos la lista de géneros a la vista 
        modelo.addAttribute("listaGeneros", generoServicio.listarTodos());
        return "formulario";
    }


    @PostMapping("/guardar")
    public String guardarPlaylist(@ModelAttribute("playlist") Playlist playlist) {
        playlistServicio.guardar(playlist);
        return "redirect:/playlists";
    }

     @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable int id, Model modelo) {
        modelo.addAttribute("playlist", playlistServicio.obtenerPorId(id));
        modelo.addAttribute("listaGeneros", generoServicio.listarTodos());
        return "formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarPlaylist(@PathVariable int id) {
        playlistServicio.eliminar(id);
        return "redirect:/playlists";
    }
}