package estudos.jpaEstudos.jpaSpring.repository;

import estudos.jpaEstudos.jpaSpring.model.Autor;
import estudos.jpaEstudos.jpaSpring.model.GeneroLivro;
import estudos.jpaEstudos.jpaSpring.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface LivroRepository extends JpaRepository<Livro, UUID> {

    // query method
    List<Livro> findByAutor(Autor autor);

    List<Livro> findByTitulo(String titulo);

    List<Livro> findByIsbn(String uuid);

    List<Livro> findByDataPublicacaoBetween(LocalDate inicio, LocalDate fim);

    // select l.* from livro as l order by l.titulo.
    @Query("select l from Livro as l order by l.titulo")
    List<Livro> listarTodos();


    @Query("select a from Livro l join l.autor a")
    List<Autor> listarAutoresDosLivros();

    @Query("""
        select l.genero from Livro l join l.autor a
        where a.nacionalidade = 'Brasil'
            order by l.genero
    """)
    List<String> listarGenerosAutoresBrasileiros();


    @Query("select l from Livro l where l.genero = :genero order by :paramOrdenacao")
    List<Livro> findByGeneroOrdenacao(
            @Param("genero") GeneroLivro generoLivro,
            @Param("paramOrdenacao") String nomePropriedade
    );

    @Query("select l from Livro l where l.genero = ?1 order by ?2")
    List<Livro> findByGeneroPositional(GeneroLivro generoLivro, String nomePropriedade);

    @Modifying
    @Transactional
    @Query("delete from Livro where genero = :genero and isbn = :isbn")
    void deleteLivroByGeneroAndIsbn
            (
            @Param("genero") GeneroLivro genero,
            @Param("isbn") String isbn
    );

    @Modifying
    @Transactional
    @Query("update Livro set dataPublicacao = ?1")
    void updateDataPublicacao(LocalDate novaData);
}
