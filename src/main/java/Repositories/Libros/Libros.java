package Repositories.Libros;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface Libros extends JpaRepository<Libros, Long> {
    Optional<Libros> findByIsbn(String isbn);
}

