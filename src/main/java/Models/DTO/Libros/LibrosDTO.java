package Models.DTO.Libros;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
public class LibrosDTO {
    private Long id;
    @NotBlank(message = "El título no puede estar vacío")
    @Size(max = 200, message = "El título no puede ser mayor de los 200 caracteres")
    private String titulo;
    @NotBlank(message = "El ISBN no puede estar vacío")
    @Size(max = 20, message = "El isbn no puede ser mayor de los 20 caracteres")
    private String isbn;
    private Integer anioPublicacion;
    private String genero;
    @NotNull(message = "Debe decir el ID del autor")
    private Long autorId;
    private LocalDate fechaRegistro;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public Integer getAnioPublicacion() { return anioPublicacion; }
    public void setAnioPublicacion(Integer anioPublicacion) { this.anioPublicacion = anioPublicacion; }
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
    public Long getAutorId() { return autorId; }
    public void setAutorId(Long autorId) { this.autorId = autorId; }
    public LocalDate getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDate fechaRegistro) { this.fechaRegistro = fechaRegistro; }
}