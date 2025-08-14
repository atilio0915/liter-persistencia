package com.example.literAlura.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    private String lingua;

    private int numeroDownloads;

    @OneToMany(mappedBy = "livro", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Autor> autores = new ArrayList<>();

    public Livro() {}

    public Livro(String titulo, String lingua, int numeroDownloads) {
        this.titulo = titulo;
        this.lingua = lingua;
        this.numeroDownloads = numeroDownloads;
    }

    // Adicionar autor ao livro
    public void adicionarAutor(Autor autor) {
        autor.setLivro(this); // garante que o autor saiba qual livro ele pertence
        autores.add(autor);
    }

    @Override
    public String toString() {
        return "Livro{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", lingua='" + lingua + '\'' +
                ", numeroDownloads=" + numeroDownloads +
                ", autores=" + autores +
                '}';
    }

    // Getters e setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getLingua() { return lingua; }
    public void setLingua(String lingua) { this.lingua = lingua; }
    public int getNumeroDownloads() { return numeroDownloads; }
    public void setNumeroDownloads(int numeroDownloads) { this.numeroDownloads = numeroDownloads; }
    public List<Autor> getAutores() { return autores; }
    public void setAutores(List<Autor> autores) { this.autores = autores; }
}
