package Controller.Libros;
import Exceptions.Libros.ExceptionColumnaDuplicada;
import Exceptions.Libros.ExceptionLibroNoEncontrado;
import Models.DTO.Libros.LibrosDTO;
import Service.Libros.LibrosService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/api/libros")
@CrossOrigin
public class LibrosController {
    @Autowired
    private LibrosService service;
    // Obtener todos los libros
    @GetMapping("/obtenerLibros")
    private ResponseEntity<List<LibrosDTO>> obtenerLibros() {
        List<LibrosDTO> libros = service.getAllLibros();
        if (libros == null || libros.isEmpty()) {
            return ResponseEntity.badRequest().body(null);
        }
        return ResponseEntity.ok(libros);
    }
    // Crear nuevo libro
    @PostMapping("/nuevoLibro")
    private ResponseEntity<Map<String, Object>> insertarLibro(@Valid @RequestBody LibrosDTO json, HttpServletRequest request) {
        try {
            LocalDate fechaActual = LocalDate.now();
            json.setFechaRegistro(fechaActual);
            LibrosDTO response = service.insert(json);
            if (response == null) {
                return ResponseEntity.badRequest().body(Map.of(
                        "Error", "Inserción incorrecta",
                        "Estado", "Inserción fallida",
                        "Descripción", "Verifique los valores ingresados"
                ));
            }
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                    "Estado", "Completado",
                    "Datos", response
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of(
                            "Estado", "Error",
                            "Mensaje", "Error al registrar el libro",
                            "Detalle", e.getMessage()
                    ));
        }
    }
    // Actualizar libro
    @PutMapping("/actualizarLibro/{id}")
    public ResponseEntity<?> actualizarLibro(
            @PathVariable Long id,
            @Valid @RequestBody LibrosDTO libro,
            BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            Map<String, String> errores = new HashMap<>();
            bindingResult.getFieldErrors().forEach(error ->
                    errores.put(error.getField(), error.getDefaultMessage()));
            return ResponseEntity.badRequest().body(errores);
        }
        try {
            LibrosDTO libroActualizado = service.update(id, libro);
            return ResponseEntity.ok(libroActualizado);
        } catch (ExceptionLibroNoEncontrado e) {
            return ResponseEntity.notFound().build();
        } catch (ExceptionColumnaDuplicada e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(
                    Map.of("Error", "Datos duplicados", "Columna", e.getColumnaDuplicada())
            );
        }
    }
    // Eliminar libro
    @DeleteMapping("/eliminarLibro/{id}")
    public ResponseEntity<Map<String, Object>> eliminarLibro(@PathVariable Long id) {
        try {
            if (!service.eliminar(id)) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .header("Error", "Libro no encontrado")
                        .body(Map.of(
                                "Error", "No encontrado",
                                "Mensaje", "El libro no ha sido encontrado",
                                "Tiempo", Instant.now().toString()
                        ));
            }
            return ResponseEntity.ok().body(Map.of(
                    "Estado", "Proceso completado",
                    "Mensaje", "Libro eliminado exitosamente"
            ));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(Map.of(
                    "Estado", "Error",
                    "Mensaje", "Error al eliminar el libro",
                    "Detalle", e.getMessage()
            ));
        }
    }
}