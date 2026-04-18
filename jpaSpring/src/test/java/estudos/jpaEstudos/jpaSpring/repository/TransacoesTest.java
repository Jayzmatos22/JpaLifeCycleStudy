package estudos.jpaEstudos.jpaSpring.repository;

import estudos.jpaEstudos.jpaSpring.service.TransacaoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Commit;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
public class TransacoesTest {

    @Autowired
    TransacaoService transacaoService;

    @Test
    void transacaoSimples(){
        transacaoService.executar();
    }

    @Test
    void atualizarTest(){
        transacaoService.atualizarSemAlterar();
    }
}
