package com.SpotifyBOOT.demo.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "generos")
public class Genero {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int intId;

    @Column(name = "nombre", nullable = false, length = 20)
    private String strNombre;  

    // Relación: Un género tiene muchas playlists 
    @OneToMany(mappedBy = "genero", cascade = CascadeType.PERSIST)
    private List<Playlist> playlists;

    // Constructores, Getters y Setters
    public Genero() {}
    public int getIntId() { return intId; }
    public void setIntId(int intId) { this.intId = intId; }
    public String getStrNombre() { return strNombre; }
    public void setStrNombre(String strNombre) { this.strNombre = strNombre; }
}