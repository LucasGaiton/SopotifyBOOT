package com.SpotifyBOOT.demo.model;


import jakarta.persistence.*;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "playlists") 
public class Playlist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private int intId; 

    @Column(name = "titulo", nullable = false, length = 50) 
    private String strTitulo;

    @Column(name = "interprete", nullable = false, length = 40) 
    private String strInterprete;

    @Column(name = "cantidad_temas") 
    private int intTemas;

    @Column(name = "duracion_total")  
    private double dblDuracion;

    // --- Constructores ---
    public Playlist() {
    }

    public Playlist(String strTitulo, String strInterprete, int intTemas, double dblDuracion) {
        this.strTitulo = strTitulo;
        this.strInterprete = strInterprete;
        this.intTemas = intTemas;
        this.dblDuracion = dblDuracion;
    }

    // --- Getters y Setters ---
    
    public int getIntId() { return intId; }
    public void setIntId(int intId) { this.intId = intId; }

    public String getStrTitulo() { return strTitulo; }
    public void setStrTitulo(String strTitulo) { this.strTitulo = strTitulo; }

    public String getStrInterprete() { return strInterprete; }
    public void setStrInterprete(String strInterprete) { this.strInterprete = strInterprete; }

    public int getIntTemas() { return intTemas; }
    public void setIntTemas(int intTemas) { this.intTemas = intTemas; }

    public double getDblDuracion() { return dblDuracion; }
    public void setDblDuracion(double dblDuracion) { this.dblDuracion = dblDuracion; }


     // Relación: Muchas playlists pertenecen a un solo género
    @ManyToOne
    @JoinColumn(name = "genero_id") // Clave foránea en la BD 
    private Genero genero;
    
    public Genero getGenero() { return genero; }
    public void setGenero(Genero genero) { this.genero = genero; }
}