package Exceptions.Libros;
public class ExceptionLibroNoEncontrado extends RuntimeException {
    public ExceptionLibroNoEncontrado(String mensaje) {
        super(mensaje);
    }
}
