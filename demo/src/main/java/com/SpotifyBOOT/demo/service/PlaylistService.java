package com.SpotifyBOOT.demo.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.SpotifyBOOT.demo.model.Playlist;
import com.SpotifyBOOT.demo.repository.PlaylistRepository;

@Service
public class PlaylistService {

    @Autowired
    private PlaylistRepository repositorio;

    public List<Playlist> listarTodas() {
        return repositorio.findAll();
    }

    public void guardar(Playlist playlist) {
        repositorio.save(playlist);
    }

    public Playlist obtenerPorId(int id) {
        return repositorio.findById(id).orElse(null);
    }

    public void eliminar(int id) {
        repositorio.deleteById(id);
    }
}