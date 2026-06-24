package com.SpotifyBOOT.demo.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.SpotifyBOOT.demo.model.Genero;
import com.SpotifyBOOT.demo.repository.GeneroRepository;

@Service
public class GeneroService {
    @Autowired
    private GeneroRepository repositorio;

    public List<Genero> listarTodos() {
        return repositorio.findAll();
    }
}
