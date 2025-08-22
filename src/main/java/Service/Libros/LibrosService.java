package Service.Libros;
import Exceptions.Libros.ExceptionColumnaDuplicada;
import Exceptions.Libros.ExceptionLibroNoEncontrado;
import Models.DTO.Libros.LibrosDTO;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
@Service
public class LibrosService {

    // Simulación de una base de datos en memoria (solo para pruebas)
    private final List<LibrosDTO> libros = new ArrayList<>();
    // Obtener todos los libros
    public List<LibrosDTO> getAllLibros() {
        return libros.isEmpty() ? null : libros;
    }
    // Insertar un libro nuevo
    public LibrosDTO insert(LibrosDTO libro) {
        // Validar si ya existe un libro con el mismo título
        Optional<LibrosDTO> libroExistente = libros.stream()
                .filter(l -> l.getTitulo().equalsIgnoreCase(libro.getTitulo()))
                .findFirst();
        if (libroExistente.isPresent()) {
            throw new ExceptionColumnaDuplicada("titulo");
        }
        // Generar un ID automático
        libro.setId((long) (libros.size() + 1));
        libros.add(libro);
        return libro;
    }
    // Actualizar libro
    public LibrosDTO update(Long id, LibrosDTO libro) {
        LibrosDTO libroExistente = libros.stream()
                .filter(l -> l.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ExceptionLibroNoEncontrado("Libro no encontrado con id " + id));
        // Verificar duplicados por título (si cambia)
        boolean existeDuplicado = libros.stream()
                .anyMatch(l -> !l.getId().equals(id) && l.getTitulo().equalsIgnoreCase(libro.getTitulo()));
        if (existeDuplicado) {
            throw new ExceptionColumnaDuplicada("titulo");
        }
        // Actualizar datos
        libroExistente.setTitulo(libro.getTitulo());
        libroExistente.setIsbn(libro.getIsbn());
        libroExistente.setFechaRegistro(libro.getFechaRegistro());
        return libroExistente;
    }
    // Eliminar libro
    public boolean eliminar(Long id) {
        return libros.removeIf(libro -> libro.getId().equals(id));
    }
}