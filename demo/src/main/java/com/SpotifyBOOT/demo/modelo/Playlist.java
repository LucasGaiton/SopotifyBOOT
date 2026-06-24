package com.SpotifyBOOT.demo.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Entidad que representa la tabla principal PLAYLIST según el Caso de Estudio.
 */
@Entity
@Table(name = "playlists") // Define el nombre de la tabla en la BD 
public class Playlist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Generación autoincremental
    private int intId; // PK: Numérico 5 

    @Column(name = "titulo", nullable = false, length = 50) // Texto 50 
    private String strTitulo;

    @Column(name = "interprete", nullable = false, length = 40) // Texto 40 
    private String strInterprete;

    @Column(name = "cantidad_temas") // Numérico 3 
    private int intTemas;

    @Column(name = "duracion_total") // Numérico 5 con 2 decimales 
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
    // (Deben incluirse para todos los atributos según los estándares)
    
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
}