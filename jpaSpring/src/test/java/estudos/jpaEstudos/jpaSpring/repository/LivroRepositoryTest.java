package estudos.jpaEstudos.jpaSpring.repository;

import estudos.jpaEstudos.jpaSpring.model.Autor;
import estudos.jpaEstudos.jpaSpring.model.GeneroLivro;
import estudos.jpaEstudos.jpaSpring.model.Livro;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class LivroRepositoryTest {
    @Autowired
    LivroRepository livroRepository;
    @Autowired
    AutorRepository autorRepository;

    @Test
    void salvarTest(){
        Livro livro = new Livro();
        livro.setIsbn("01110-33322");
        livro.setTitulo("livro de romance aleatorio");
        livro.setPreco(BigDecimal.valueOf(100));
        livro.setGenero(GeneroLivro.ROMANCE);
        livro.setDataPublicacao((LocalDate.of(1999, 2, 2)));

        Autor autor = autorRepository.
                findById(UUID.fromString("46c6b1ac-2a99-43bb-9ed4-5b05bc7269ef")).orElse(null);

        livro.setAutor(autor);
        livroRepository.save(livro);
    }

    @Test
    void salvarCascadeTest(){
        Livro livro = new Livro();
        livro.setIsbn("09090-33322");
        livro.setTitulo("livro de biografia aleatorio");
        livro.setPreco(BigDecimal.valueOf(100));
        livro.setGenero(GeneroLivro.BIOGRAFIA);
        livro.setDataPublicacao((LocalDate.of(1999, 2, 2)));

        Autor autor = new Autor();
        autor.setNome("João");
        autor.setNacionalidade("Brasil");
        autor.setDataNascimento(LocalDate.of(2012, 9, 12));

        livro.setAutor(autor);
        livroRepository.save(livro);
    }

    @Test
    void atualizarAutor(){
        var livroParaAtualizar = livroRepository.
                findById(UUID.fromString("7edf80bb-b72e-47b7-b7d3-5f0c4c40177d"))
                .orElse(null);

        Autor autor = autorRepository.findById(UUID.fromString("8036e38a-0a8e-4d0d-8eab-8f53bac93bab")).orElse(null);

        livroParaAtualizar.setAutor(autor);

        livroRepository.save(livroParaAtualizar);
    }

    @Transactional
    @Test
    void buscarLivro(){
        UUID id = UUID.fromString("52b45ff7-2b3a-4d7b-94b8-12224448e4c5");
        Livro livro = livroRepository.findById(id).orElse(null);
        Autor autorDoLivro = livro.getAutor();

        System.out.println("autor livro: "+autorDoLivro.getNome());
        System.out.println("titulo livro: "+livro.getTitulo());
    }

    @Test
    void pesquisarPorTitulo(){
        List<Livro> livrosLista = livroRepository.findByTitulo("livro de misterio teste");
        livrosLista.forEach(System.out::println);
    }

    @Test
    void pesquisarPorIsbno(){
        List<Livro> livrosLista = livroRepository.findByIsbn("02290-34322");
        livrosLista.forEach(System.out::println);
    }

    @Test
    void listarTodosOsLivros(){
        var resultado = livroRepository.listarTodos();
        resultado.forEach(System.out::println);
    }

    @Test
    @Transactional
    void listarAutores(){
        var resultado = livroRepository.listarAutoresDosLivros();
        resultado.forEach(System.out::println);
    }

    @Test
    void listarGenerosAutoresBr(){
        var resultado = livroRepository.listarGenerosAutoresBrasileiros();
        resultado.forEach(System.out::println);
    }

    @Test
    void listarGenerosQueryParam(){
        var resultado = livroRepository.findByGeneroOrdenacao(GeneroLivro.ROMANCE, "dataPublicacao");
        resultado.forEach(System.out::println);
    }


    @Test
    void findByGeneroPositional(){
        var resultado = livroRepository.findByGeneroPositional(GeneroLivro.ROMANCE, "dataPublicacao");
        resultado.forEach(System.out::println);
    }

    //deleteLivroByGeneroAndIsbn

    @Test
    void deleteLivroByGeneroAndIsbnTest(){
        livroRepository.deleteLivroByGeneroAndIsbn(GeneroLivro.ROMANCE, "02291-34322");

    }

    @Test
    void updateDataPublicacaoLivro(){
        livroRepository.updateDataPublicacao(LocalDate.of(1991, 5, 2));

    }


}