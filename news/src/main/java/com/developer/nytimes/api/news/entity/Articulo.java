package com.developer.nytimes.api.news.entity;

import com.developer.nytimes.api.news.model.guardian.ResultadoTGuardian;
import com.developer.nytimes.api.news.model.nytimes.Documentos;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "articulos")
public class Articulo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(columnDefinition = "TEXT")
    private String titulo;
    @Column(columnDefinition = "TEXT")
    private String descripcion;
    private String tipo;
    @Column(columnDefinition = "TEXT")
    private String url;
    private String fuente;// "nytimes" o "guardian"
    private String fechaPublicacion;
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "articulos_autores",
            joinColumns = @JoinColumn(name = "articulo_id"),
            inverseJoinColumns = @JoinColumn(name = "autor_id")
    )
    private List<Autor> autores = new ArrayList<>();

    public Articulo() {}

    //Constructor desde NYTimes
    public Articulo(Documentos doc){
        this.titulo = doc.titular().principal();
        this.descripcion = doc.descripcion();
        this.tipo = doc.tipoDelDocumento();
        this.url = doc.webURL();
        this.fuente = "nytimes";
        this.fechaPublicacion = doc.fechaPublicacion();
    }

    //Constructor desde Guardian
    public Articulo(ResultadoTGuardian doc){
        this.titulo = doc.titulo();
        this.descripcion = doc.campos().descripcion();
        this.tipo = doc.tipoArticulo();
        this.url = doc.url();
        this.fuente = "guardian";
        this.fechaPublicacion = doc.fechaPublicacion();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getFuente() {
        return fuente;
    }

    public void setFuente(String fuente) {
        this.fuente = fuente;
    }

    public String getFechaPublicacion() {
        return fechaPublicacion;
    }

    public void setFechaPublicacion(String fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    public List<Autor> getAutores() {
        return autores;
    }

    public void setAutores(List<Autor> autores) {
        this.autores = autores;
    }
}
