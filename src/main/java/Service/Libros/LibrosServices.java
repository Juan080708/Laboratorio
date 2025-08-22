package Services.Libros;
import Models.DTO.Libros.LibrosDTO;
import java.util.List;
public interface LibrosServices {
    List<LibrosDTO> obtenerTodos();
    LibrosDTO insertar(LibrosDTO libro);
    LibrosDTO actualizar(Long id, LibrosDTO libro);
    boolean eliminar(Long id);
}