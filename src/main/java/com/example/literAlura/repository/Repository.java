package com.example.literAlura.repository;

import com.example.literAlura.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface Repository extends JpaRepository<Livro, Long> {

    @Query("SELECT DISTINCT l FROM Livro l LEFT JOIN FETCH l.autores")
    List<Livro> findAllComAutores();
}
