package estudos.jpaEstudos.jpaSpring;

import estudos.jpaEstudos.jpaSpring.model.Autor;
import estudos.jpaEstudos.jpaSpring.repository.AutorRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);

	}

}
