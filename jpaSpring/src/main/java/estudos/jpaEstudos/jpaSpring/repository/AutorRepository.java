package estudos.jpaEstudos.jpaSpring.repository;

import estudos.jpaEstudos.jpaSpring.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AutorRepository extends JpaRepository<Autor, UUID> {
}
