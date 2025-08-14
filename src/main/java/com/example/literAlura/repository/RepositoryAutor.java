package com.example.literAlura.repository;

import com.example.literAlura.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface RepositoryAutor extends JpaRepository<Autor, Long> {

    @Query("SELECT a FROM Autor a WHERE a.livro IS NOT NULL")
    List<Autor> listarAutoresRegistrados();

    Optional<Autor> findByNome(String nome);

}

