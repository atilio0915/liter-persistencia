package com.example.literAlura.model;

import com.example.literAlura.dto.AutorRecord;
import com.example.literAlura.dto.DadosLivro;
import com.example.literAlura.repository.Repository;
import com.example.literAlura.repository.RepositoryAutor;
import com.example.literAlura.service.ConsumoApi;
import com.example.literAlura.service.ConverteDados;
import com.example.literAlura.service.ResultadoBusca;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Scanner;

@Component
public class Principal implements CommandLineRunner {

    @Autowired
    private Repository repositorioLivro;

    @Autowired
    private RepositoryAutor repositorioAutor;

    private final ConsumoApi consumo = new ConsumoApi();
    private final ConverteDados converteDados = new ConverteDados();
    private final Scanner leitura = new Scanner(System.in);

    @Override
    public void run(String... args) {
        exibirMenu();
    }

    private void exibirMenu() {
        int opcao;
        do {
            System.out.println("""
                    1 - Buscar livros pelo título
                    2 - Listar livros registrados
                    3 - Listar autores registrados
                    0 - Sair
                    """);
            System.out.print("Escolha a opção: ");
            opcao = leitura.nextInt();
            leitura.nextLine(); // limpar buffer

            switch (opcao) {
                case 1 -> buscarLivrosTitulo();
                case 2 -> listarLivrosRegistrados();
                case 3 -> listarAutoresRegistrados();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private void buscarLivrosTitulo() {
        System.out.print("Digite o título do livro: ");
        String titulo = leitura.nextLine();
        String url = "https://gutendex.com/books?search=" + URLEncoder.encode(titulo, StandardCharsets.UTF_8);

        try {
            String dadosJson = consumo.obterDados(url);
            ResultadoBusca resultado = converteDados.obterDados(dadosJson, ResultadoBusca.class);

            if (resultado.getResults().isEmpty()) {
                System.out.println("Nenhum livro encontrado.");
                return;
            }

            // Pegando o primeiro livro com autores
            DadosLivro dadosLivro = resultado.getResults().stream()
                    .filter(dl -> dl.autores() != null && !dl.autores().isEmpty())
                    .findFirst().orElse(null);

            if (dadosLivro == null) {
                System.out.println("Nenhum livro com autores encontrado.");
                return;
            }

            // Criar Livro
            Livro livro = new Livro(
                    dadosLivro.titulo(),
                    dadosLivro.lingua() != null ? String.join(",", dadosLivro.lingua()) : "",
                    dadosLivro.numeroDowloads() != null ? dadosLivro.numeroDowloads() : 0
            );

            // Associar autores
            for (AutorRecord ar : dadosLivro.autores()) {
                Autor autor = repositorioAutor.findByNome(ar.nome())
                        .orElseGet(() -> new Autor(ar.nome()));
                autor.setLivro(livro); // bidirecional
                livro.adicionarAutor(autor);
            }

            repositorioLivro.save(livro);

            System.out.println("Livro registrado com sucesso!");
            livro.getAutores().forEach(a -> System.out.println(" - " + a.getNome()));

        } catch (Exception e) {
            System.out.println("Erro ao buscar livro: " + e.getMessage());
        }
    }

    private void listarLivrosRegistrados() {
        List<Livro> livros = repositorioLivro.findAllComAutores();

        if (livros.isEmpty()) {
            System.out.println("Nenhum livro registrado.");
            return;
        }

        for (Livro livro : livros) {
            System.out.println("Título: " + livro.getTitulo());
            System.out.println("Idioma: " + livro.getLingua());
            System.out.println("Downloads: " + livro.getNumeroDownloads());
            System.out.println("Autores:");
            livro.getAutores().forEach(a -> System.out.println(" - " + a.getNome()));
            System.out.println("----------------------------");
        }
    }

    private void listarAutoresRegistrados() {
        List<Autor> autores = repositorioAutor.listarAutoresRegistrados();

        if (autores.isEmpty()) {
            System.out.println("Nenhum autor registrado.");
            return;
        }

        System.out.println("Autores registrados:");
        autores.forEach(a -> System.out.println("- " + a.getNome() + " (Livro: " + a.getLivro().getTitulo() + ")"));
    }
}
