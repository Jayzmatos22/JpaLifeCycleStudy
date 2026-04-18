package estudos.jpaEstudos.jpaSpring.repository;

import estudos.jpaEstudos.jpaSpring.model.Autor;
import estudos.jpaEstudos.jpaSpring.model.GeneroLivro;
import estudos.jpaEstudos.jpaSpring.model.Livro;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@SpringBootTest
public class AutorRepositoryTest {

    @Autowired
    AutorRepository autorRepository;

    @Autowired
    LivroRepository livroRepository;

    @Test
    public void salvar(){
        Autor autor = new Autor();
        autor.setNome("Maria");
        autor.setNacionalidade("Brasil");
        autor.setDataNascimento(LocalDate.of(2022, 9, 12));
        var autorSalvo = autorRepository.save(autor);
        System.out.println("autor salvo: "+ autorSalvo);
    }

    @Test
    public void atualizar(){
        var id = UUID.fromString("b379d776-1c4b-437c-8d35-c2a097c2c786");

        Optional<Autor> possivelAutor = autorRepository.findById(id);
        if(possivelAutor.isPresent()){
            Autor autorEcontrado = possivelAutor.get();
            System.out.println("dados do autor: "+ autorEcontrado);
            autorEcontrado.setDataNascimento(LocalDate.of(2000, 1, 20));
            autorRepository.save(autorEcontrado);
        }

    }

    @Test
    public void listar(){
        List<Autor> autores = autorRepository.findAll();
        autores.forEach(System.out::println);
    }

    @Test
    public void count(){
        System.out.println("contagem de autores: "+ autorRepository.count());
    }

    @Test
    public void deletar(){
        System.out.println("contagem de autores 1 ");
        count();
        var id = UUID.fromString("b379d776-1c4b-437c-8d35-c2a097c2c786");

        Optional<Autor> possivelAutor = autorRepository.findById(id);
        if(possivelAutor.isPresent()){
            autorRepository.deleteById(id);
            System.out.println("contagem de autores 2 ");
            count();
        }
    }

    @Test
    public void salvarAutorComLivros(){
        Autor autor = new Autor();
        autor.setNome("douglas");
        autor.setNacionalidade("Brasil");
        autor.setDataNascimento(LocalDate.of(2003, 2, 22));


        Livro livro = new Livro();
        livro.setIsbn("02111-34322");
        livro.setTitulo("livro de ficcao teste");
        livro.setPreco(BigDecimal.valueOf(70));
        livro.setGenero(GeneroLivro.FICCAO);
        livro.setDataPublicacao((LocalDate.of(1995, 5, 2)));
        livro.setAutor(autor);

        Livro livro2 = new Livro();
        livro2.setIsbn("02291-34322");
        livro2.setTitulo("livro de fantasia teste");
        livro2.setPreco(BigDecimal.valueOf(30));
        livro2.setGenero(GeneroLivro.FANTASIA);
        livro2.setDataPublicacao((LocalDate.of(2000, 5, 1)));
        livro2.setAutor(autor);

        autor.setLivros(new ArrayList<>());
        autor.getLivros().add(livro);
        autor.getLivros().add(livro2);

        autorRepository.save(autor);
        livroRepository.saveAll(autor.getLivros());

    }

    @Test
    void buscarLivrosDoAutor() {
        var idAutor = UUID.fromString("52b45ff7-2b3a-4d7b-94b8-12224448e4c5");

        // 1. Busca o Autor real no banco
        Autor autorEncontrado = autorRepository.findById(idAutor)
                .orElseThrow(() -> new RuntimeException("Autor não encontrado!"));

        // 2. Passa o Autor para o método que você criou no LivroRepository
        List<Livro> livrosDesteAutor = livroRepository.findByAutor(autorEncontrado);

        // 3. Imprime para ver a mágica!
        livrosDesteAutor.forEach(livro -> System.out.println("Livro: " + livro.getTitulo()));
    }
}
