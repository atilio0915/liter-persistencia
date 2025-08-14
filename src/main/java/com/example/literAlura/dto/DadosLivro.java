package com.example.literAlura.model;


import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosLivro (@JsonAlias("title") String titulo,
                          List<AutorRecord> autores,
                          @JsonAlias("languages") List<String> lingua,
                          @JsonAlias("download_count") Integer numeroDowloads){
}
