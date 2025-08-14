package repository;

import com.example.literAlura.model.Autor;
import com.example.literAlura.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface Repository extends JpaRepository<Livro, Long> {
    @Query("Select l From Livro l ")
    List<Livro> ListarLivrosRegistrados();

    @Query("Select  l.autor From Livro l JOIN l.autor a ")
    List<Autor> ListarAutoresRegistrados();

}
