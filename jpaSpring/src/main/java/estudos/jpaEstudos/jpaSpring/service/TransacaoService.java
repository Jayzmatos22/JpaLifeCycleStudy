package estudos.jpaEstudos.jpaSpring.service;

import estudos.jpaEstudos.jpaSpring.model.Autor;
import estudos.jpaEstudos.jpaSpring.model.GeneroLivro;
import estudos.jpaEstudos.jpaSpring.model.Livro;
import estudos.jpaEstudos.jpaSpring.repository.AutorRepository;
import estudos.jpaEstudos.jpaSpring.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Service
public class TransacaoService {

    @Autowired
    private AutorRepository autorRepository;
    @Autowired
    private LivroRepository livroRepository;

    @Transactional
    public void atualizarSemAlterar(){
        var livro = livroRepository.findById(UUID.fromString("c35bf58b-f393-4e10-812f-ff44a23379dd"))
                .orElseThrow(() -> new RuntimeException("Livro não achado"));
        livro.setDataPublicacao(LocalDate.of(2022, 2, 1));

    }

    @Transactional
    public void executar(){

        Autor autor = new Autor();
        autor.setNome("monica sirqueira");
        autor.setNacionalidade("irlanda");
        autor.setDataNascimento(LocalDate.of(2003, 2, 22));

        autorRepository.save(autor);


        Livro livro = new Livro();
        livro.setIsbn("02290-34322");
        livro.setTitulo("livro da monica");
        livro.setPreco(BigDecimal.valueOf(90));
        livro.setGenero(GeneroLivro.FICCAO);
        livro.setDataPublicacao((LocalDate.of(1990, 5, 2)));
        livro.setAutor(autor);


    }
}
